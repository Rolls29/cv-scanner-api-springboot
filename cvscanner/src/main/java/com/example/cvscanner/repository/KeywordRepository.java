package com.example.cvscanner.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.cvscanner.domain.Keyword;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Repository
public interface KeywordRepository extends JpaRepository<Keyword, Long>, JpaSpecificationExecutor<Keyword> {

	List<Keyword> findByKeywordIsActive(boolean isActive);

	boolean existsByKeywordPhraseIgnoreCase(@NotBlank @Size(max = 255) String keywordPhrase);

}
