package com.example.cvscanner.api;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.cvscanner.domain.Keyword;
import com.example.cvscanner.dto.CreateKeywordRequest;
import com.example.cvscanner.dto.KeywordResponse;
import com.example.cvscanner.dto.KeywordSearchResponse;
import com.example.cvscanner.dto.ToggleKeywordRequest;
import com.example.cvscanner.service.KeywordService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/keywords")
@RequiredArgsConstructor
@Slf4j
public class KeywordController {

    private final KeywordService keywordService;

    @PostMapping
    public ResponseEntity<KeywordResponse> createKeyword(@RequestBody @Valid CreateKeywordRequest request) {

        if (keywordService.existsByKeywordPhraseIgnoreCase(request.keywordPhrase())) {
            throw new RuntimeException("Keyword already exists: " + request.keywordPhrase());
        }

        log.info("Creating keyword: {}", request);
        Keyword keyword = keywordService.createKeyword(request);

        KeywordResponse response = new KeywordResponse(
                keyword.getKeywordId(),
                keyword.getKeywordPhrase(),
                keyword.isKeywordIsActive(),
                keyword.getCreatedAt(),
                keyword.getUpdatedAt()
        );

        log.info("Keyword created: {}", response);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{keywordId}")
    public ResponseEntity<KeywordResponse> updateKeyword(@PathVariable Long keywordId,
                                                         @RequestBody @Valid CreateKeywordRequest request) {

        log.info("Updating keyword id {}: {}", keywordId, request);
        Keyword keyword = keywordService.updateKeyword(keywordId, request);

        KeywordResponse response = new KeywordResponse(
                keyword.getKeywordId(),
                keyword.getKeywordPhrase(),
                keyword.isKeywordIsActive(),
                keyword.getCreatedAt(),
                keyword.getUpdatedAt()
        );

        log.info("Keyword updated: {}", response);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{keywordId}")
    public ResponseEntity<KeywordResponse> getKeywordById(@PathVariable Long keywordId) {

        log.info("Fetching keyword by id: {}", keywordId);
        Optional<Keyword> optionalKeyword = keywordService.getKeywordById(keywordId);

        if (optionalKeyword.isEmpty()) {
            log.warn("Keyword id {} not found", keywordId);
            return ResponseEntity.status(404).body(null);
        }

        Keyword keyword = optionalKeyword.get();
        KeywordResponse response = new KeywordResponse(
                keyword.getKeywordId(),
                keyword.getKeywordPhrase(),
                keyword.isKeywordIsActive(),
                keyword.getCreatedAt(),
                keyword.getUpdatedAt()
        );

        log.info("Keyword found: {}", response);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{keywordId}/activation")
    public ResponseEntity<KeywordResponse> toggleActivation(@PathVariable Long keywordId,
                                                            @RequestBody ToggleKeywordRequest request) {

        log.info("Toggling activation for keyword id {} to {}", keywordId, request.keywordIsActive());
        Keyword keyword = keywordService.toggleActivation(keywordId, request.keywordIsActive());

        KeywordResponse response = new KeywordResponse(
                keyword.getKeywordId(),
                keyword.getKeywordPhrase(),
                keyword.isKeywordIsActive(),
                keyword.getCreatedAt(),
                keyword.getUpdatedAt()
        );

        log.info("Keyword activation toggled: {}", response);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{keywordId}")
    public ResponseEntity<Void> deleteKeyword(@PathVariable Long keywordId) {
        log.info("Deleting keyword id: {}", keywordId);

        Optional<Keyword> deleted = keywordService.getKeywordById(keywordId);

        if (deleted.isEmpty()) {
            log.warn("Keyword id {} not found for deletion", keywordId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Keyword not found");
        }

        keywordService.deleteKeywordById(keywordId);
        log.info("Keyword id {} deleted successfully", keywordId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<KeywordSearchResponse> searchKeywords(@RequestParam(required = false) String q,
                                                                @RequestParam(required = false) Boolean keywordIsActive,
                                                                Pageable pageable) {

        log.info("Searching keywords. Query: '{}', Active: {}, Page: {}", q, keywordIsActive, pageable);

        Specification<Keyword> spec = Specification.where(null);

        if (q != null && !q.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("keywordPhrase")), "%" + q.toLowerCase() + "%"));
        }

        if (keywordIsActive != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("keywordIsActive"), keywordIsActive));
        }

        Page<Keyword> page = keywordService.searchKeywords(spec, pageable);

        KeywordSearchResponse response = new KeywordSearchResponse(
                page.getNumber() + 1,
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.getContent().stream()
                        .map(k -> new KeywordResponse(
                                k.getKeywordId(),
                                k.getKeywordPhrase(),
                                k.isKeywordIsActive(),
                                k.getCreatedAt(),
                                k.getUpdatedAt()
                        ))
                        .toList()
        );

        log.info("Search results: {} items", page.getTotalElements());
        return ResponseEntity.ok(response);
    }
}
