package com.example.cvscanner.domain;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cv_scans")
public class CvScan {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "scan_id")
	private Long scanId;

	@Column(name = "cv_email")
	private String cvEmail;

	@CreationTimestamp
	@Column(updatable = false)
	private Instant processedAt;

	private String extractedCandidateEmail;
	
	private String extractedCandidateName;
	
	private String extractedPhoneNumber;

	private int matchedKeywordCount;
	
	private int totalActiveKeywordCount;

	private BigDecimal matchScore;
}