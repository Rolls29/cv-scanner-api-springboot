package com.example.cvscanner.repository;

import com.example.cvscanner.domain.CvScanMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CvScanMatchRepository extends JpaRepository<CvScanMatch, Long> {
    List<CvScanMatch> findByScanId(Long scanId);
}
