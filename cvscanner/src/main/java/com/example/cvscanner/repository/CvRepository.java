package com.example.cvscanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cvscanner.domain.Cv;


@Repository
public interface CvRepository extends JpaRepository<Cv, String> {

	String findByEmail(String email);
}
