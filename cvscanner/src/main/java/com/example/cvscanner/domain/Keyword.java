package com.example.cvscanner.domain;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "keywords")
@Getter
@Setter
public class Keyword {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "keyword_id")
	private Long keywordId;

	@Column(nullable = false, unique = true)
	private String keywordPhrase;

	@Column(name = "keyword_phrase_lower", insertable = false, updatable = false)
	private String keywordPhraseLower;

	@Column(nullable = false)
	private boolean keywordIsActive;

	@CreationTimestamp
	@Column(updatable = false)
	private Instant createdAt;

	@UpdateTimestamp
	private Instant updatedAt;
}
 