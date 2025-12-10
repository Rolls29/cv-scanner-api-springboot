package com.example.cvscanner.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cv_scan_matches")
public class CvScanMatch {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long scanMatchId;

	private Long scanId;
	
	private Long keywordId;
	
	private int occurrenceCount;
}
