package com.example.cvscanner.repository;

import com.example.cvscanner.domain.CvScan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CvScanRepository extends JpaRepository<CvScan, Long> {
    List<CvScan> findByCvEmail(String email);
}
