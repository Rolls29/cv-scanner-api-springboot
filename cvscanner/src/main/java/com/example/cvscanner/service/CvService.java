package com.example.cvscanner.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.cvscanner.domain.Cv;
import com.example.cvscanner.repository.CvRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CvService {

	private final CvRepository cvsRepository;

	public CvService(CvRepository cvsRepository) {
		this.cvsRepository = cvsRepository;
	}

	public List<Cv> getAllCvs() {
		return cvsRepository.findAll();
	}

	public Cv saveCv(Cv cv) {
		return cvsRepository.save(cv);
	}

	public String findByEmail(String email) {
		return cvsRepository.findByEmail(email);
	}
}