package com.example.cvscanner.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cvscanner.domain.Cv;
import com.example.cvscanner.service.CvService;

@RestController
@RequestMapping("/api/cvs")
public class CvController {

	private final CvService cvService;

	public CvController(CvService cvService) {
		this.cvService = cvService;
	}

	@GetMapping
	public List<Cv> getAllCvs() {
		return cvService.getAllCvs();
	}

	@PostMapping
	public Cv addCv(@RequestBody Cv cv) {
		return cvService.saveCv(cv);
	}
}
