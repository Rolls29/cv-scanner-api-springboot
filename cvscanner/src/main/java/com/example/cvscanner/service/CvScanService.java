package com.example.cvscanner.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.cvscanner.domain.CvScan;
import com.example.cvscanner.repository.CvScanRepository;

@Service
public class CvScanService {

	private final CvScanRepository cvScansRepository;

	public CvScanService(CvScanRepository cvScansRepository) {
		this.cvScansRepository = cvScansRepository;
	}

	public List<CvScan> getAllScans() {
		return cvScansRepository.findAll();
	}

	public CvScan saveScan(CvScan scan) {
		return cvScansRepository.save(scan);
	}
}