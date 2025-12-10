package com.example.cvscanner.dto;

import java.math.BigDecimal;
import java.util.List;

public record ScanResult(String extractedCandidateName, String extractedCandidateEmail, String extractedPhoneNumber,
		List<MatchedKeyword> matchedKeywords, BigDecimal matchScore, 
		int totalActiveKeywordCount, String processedAtIso) {
	public ScanResult(String extractedCandidateName, String extractedCandidateEmail, String extractedPhoneNumber,
			List<MatchedKeyword> matchedKeywords, BigDecimal matchScore, int totalActiveKeywordCount,
			String processedAtIso) {
		this.extractedCandidateName = extractedCandidateName;
		this.extractedCandidateEmail = extractedCandidateEmail;
		this.extractedPhoneNumber = extractedPhoneNumber;
		this.matchedKeywords = matchedKeywords;
		this.matchScore = matchScore;
		this.totalActiveKeywordCount = totalActiveKeywordCount;
		this.processedAtIso = processedAtIso;
	}

	public record MatchedKeyword(String keywordPhrase, int occurrenceCount) {
	}
}
