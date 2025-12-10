package com.example.cvscanner.service;

import com.example.cvscanner.domain.Keyword;
import com.example.cvscanner.dto.CreateKeywordRequest;
import com.example.cvscanner.repository.KeywordRepository;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class KeywordService {
	private final KeywordRepository keywordRepository;

	@Cacheable("activeKeywordsCache")
	public List<Keyword> getActiveKeywordsCached() {
		return keywordRepository.findByKeywordIsActive(true);
	}

	@Transactional
	@CacheEvict(value = "activeKeywordsCache", allEntries = true)
	public Keyword createKeyword(CreateKeywordRequest request) {
		Keyword keyword = new Keyword();
		keyword.setKeywordPhrase(request.keywordPhrase());
		keyword.setKeywordIsActive(request.keywordIsActive() != null && request.keywordIsActive());
		return keywordRepository.save(keyword);
	}

	@Transactional
	@CacheEvict(value = "activeKeywordsCache", allEntries = true)
	public Keyword updateKeyword(Long id, CreateKeywordRequest request) {
		Keyword keyword = keywordRepository.findById(id).orElseThrow(() -> new RuntimeException("Keyword not found"));
		keyword.setKeywordPhrase(request.keywordPhrase());
		keyword.setKeywordIsActive(request.keywordIsActive() != null && request.keywordIsActive());
		return keywordRepository.save(keyword);
	}

	@Transactional
	@CacheEvict(value = "activeKeywordsCache", allEntries = true)
	public Keyword toggleActivation(Long keywordId, Boolean keywordIsActive) {
		Keyword keyword = keywordRepository.findById(keywordId)
				.orElseThrow(() -> new RuntimeException("Keyword not found with id: " + keywordId));
		keyword.setKeywordIsActive(keywordIsActive);
		return keywordRepository.save(keyword);
	}

	public Page<Keyword> searchKeywords(Specification<Keyword> spec, Pageable pageable) {
		return keywordRepository.findAll(spec, pageable);
	}

	public Optional<Keyword> getKeywordById(Long id) {
		return keywordRepository.findById(id);
	}

	public boolean existsByKeywordPhraseIgnoreCase(@NotBlank @Size(max = 255) String keywordPhrase) {
		return keywordRepository.existsByKeywordPhraseIgnoreCase(keywordPhrase);
	}

	@Transactional
	public void deleteKeywordById(Long keywordId) {
		keywordRepository.deleteById(keywordId);
	}

}
