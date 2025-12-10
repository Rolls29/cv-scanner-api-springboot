package com.example.cvscanner.api;

import com.example.cvscanner.dto.ScanResult;
import com.example.cvscanner.service.ScanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class ScanController {

    private final ScanService scanService;

    @PostMapping("/scan")
    public ResponseEntity<ScanResult> scan(
            @RequestParam(required = false) MultipartFile file,
            @RequestParam(required = false) String rawText) throws Exception {

        log.info("Received scan request: file={} rawTextLength={}", 
                 file != null ? file.getOriginalFilename() : "null",
                 rawText != null ? rawText.length() : 0);

        ScanResult result = scanService.scan(file, rawText);

        log.info("Scan result: extractedCandidateName={}, extractedCandidateEmail={}, matchedKeywords={}", 
                 result.extractedCandidateName(), 
                 result.extractedCandidateEmail(),
                 result.matchedKeywords().size());

        return ResponseEntity.ok(result);
    }

    @PostMapping("/rescan")
    public ResponseEntity<ScanResult> rescan(@RequestParam String email) {
        log.info("Received rescan request for email: {}", email);

        ScanResult result = scanService.rescanByEmail(email);

        log.info("Rescan result: extractedCandidateName={}, extractedCandidateEmail={}, matchedKeywords={}", 
                 result.extractedCandidateName(), 
                 result.extractedCandidateEmail(),
                 result.matchedKeywords().size());

        return ResponseEntity.ok(result);
    }
}
