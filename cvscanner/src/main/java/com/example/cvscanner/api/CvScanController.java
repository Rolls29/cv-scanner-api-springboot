package com.example.cvscanner.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cvscanner.domain.CvScan;
import com.example.cvscanner.service.CvScanService;

@RestController
@RequestMapping("/api/cv-scans")
public class CvScanController {

	private final CvScanService cvScansService;

	public CvScanController(CvScanService cvScansService) {
		this.cvScansService = cvScansService;
	}

	@GetMapping
	public List<CvScan> getAllScans() {
		return cvScansService.getAllScans();
	}

	@PostMapping
	public CvScan addScan(@RequestBody CvScan scan) {
		return cvScansService.saveScan(scan);
	}
}
