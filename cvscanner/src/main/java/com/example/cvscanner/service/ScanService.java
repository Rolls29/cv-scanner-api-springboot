package com.example.cvscanner.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.example.cvscanner.domain.Cv;
import com.example.cvscanner.domain.CvScan;
import com.example.cvscanner.domain.CvScanMatch;
import com.example.cvscanner.domain.Keyword;
import com.example.cvscanner.dto.ScanResult;
import com.example.cvscanner.repository.CvRepository;
import com.example.cvscanner.repository.CvScanMatchRepository;
import com.example.cvscanner.repository.CvScanRepository;
import com.example.cvscanner.util.EmailPhoneExtractor;
import com.example.cvscanner.util.NameHeuristicExtractor;
import com.example.cvscanner.util.TextNormalizer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScanService {
	
	private final CvRepository cvRepository;
	
	private final CvScanRepository cvScanRepository;
	
	private final CvScanMatchRepository cvScanMatchRepository;
	
	private final KeywordService keywordService;
	
	private final TextNormalizer textNormalizer;
	
	private final EmailPhoneExtractor emailPhoneExtractor;
	
	private final NameHeuristicExtractor nameHeuristicExtractor;
	
	private final Tika tika = new Tika();

	@Transactional
	public ScanResult scan(MultipartFile file, String rawText) throws IOException, TikaException {
		if (file == null && (rawText == null || rawText.isBlank())) {
			throw new IllegalArgumentException("Either a file or rawText must be provided for scanning.");
		}

		String text = rawText;
		if (file != null) {
			text = tika.parseToString(file.getInputStream());
		}

		return processScan(text);
	}

	@Transactional
	public ScanResult rescanByEmail(String email) {
		Cv cv = cvRepository.findById(email).orElseThrow(() -> new RuntimeException("CV not found"));
		return processScan(cv.getCvTextContent());
	}

	private ScanResult processScan(String text) {
	    log.info("Normalizing text: {}", text);

	    String normalizedText = textNormalizer.normalizeText(text);
	    log.info("Normalized text: {}", normalizedText);

	    Optional<String> emailOpt = emailPhoneExtractor.extractEmail(normalizedText);
	    Optional<String> phoneOpt = emailPhoneExtractor.extractPhone(normalizedText);

	    String email = emailOpt.orElseThrow(() -> new RuntimeException("No email found"));

	    log.info("Extracted email: {}, phone: {}", email, phoneOpt.orElse("none"));

	    String name = nameHeuristicExtractor.extractName(normalizedText, email);

	    List<Keyword> activeKeywords = keywordService.getActiveKeywordsCached();
	    Map<String, Integer> keywordCounts = textNormalizer.countKeywordOccurrences(
	            normalizedText,
	            activeKeywords.stream().map(Keyword::getKeywordPhrase).toList()
	    );


	    // Ensure parent CV exists
	    Cv cv = cvRepository.findById(email).orElseGet(() -> {
	        Cv newCv = new Cv();
	        newCv.setEmail(email);
	        newCv.setCvTextContent(text);
	        return cvRepository.save(newCv);
	    });

	
	    CvScan scan = new CvScan();
	    scan.setCvEmail(email);
	    scan.setExtractedCandidateEmail(email);
	    scan.setExtractedCandidateName(name);
	    scan.setExtractedPhoneNumber(phoneOpt.orElse(null));
	    scan.setMatchedKeywordCount(keywordCounts.size());
	    scan.setTotalActiveKeywordCount(activeKeywords.size()); 

	    BigDecimal matchScore = activeKeywords.isEmpty()
	            ? BigDecimal.ZERO
	            : BigDecimal.valueOf(keywordCounts.size())
	                    .divide(BigDecimal.valueOf(activeKeywords.size()), 5, RoundingMode.HALF_UP);

	    scan.setMatchScore(matchScore);

	    CvScan savedScan = cvScanRepository.save(scan);
	    
	    // Update CV's last scan info
	    cv.setLastScanId(savedScan.getScanId());
	    cv.setLastScannedAt(savedScan.getProcessedAt());
	    cvRepository.save(cv);

	    keywordCounts.forEach((phrase, count) -> {
	        Keyword keyword = activeKeywords.stream()
	                .filter(k -> k.getKeywordPhrase().equalsIgnoreCase(phrase))
	                .findFirst()
	                .orElseThrow();

	        CvScanMatch match = new CvScanMatch();
	        match.setScanId(savedScan.getScanId());
	        match.setKeywordId(keyword.getKeywordId());
	        match.setOccurrenceCount(count);

	        cvScanMatchRepository.save(match);
	    });

	    return new ScanResult(
	            name,
	            scan.getExtractedCandidateEmail(),
	            scan.getExtractedPhoneNumber(),
	            keywordCounts.entrySet().stream()
	                    .map(e -> new ScanResult.MatchedKeyword(e.getKey(), e.getValue()))
	                    .toList(),
	            scan.getMatchScore(),
	            scan.getTotalActiveKeywordCount(),
	            savedScan.getProcessedAt().toString()
	    );
	}

}
