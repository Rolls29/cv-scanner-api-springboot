package com.example.cvscanner.domain;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cvs")
@Getter
@Setter
public class Cv {

	@Id
	@Column(unique = true, nullable = false)
	private String email; // <-- PRIMARY KEY

	private String originalFilename;

	@CreationTimestamp
	@Column(updatable = false)
	private Instant uploadedAt;

	private Instant lastScannedAt;

	@Column(columnDefinition = "MEDIUMTEXT")
	private String cvTextContent;

	private String extractedCandidateName;

	private String extractedPhoneNumber;

	private Long lastScanId;
}
