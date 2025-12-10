package com.example.cvscanner;

import java.time.Instant;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class CvscannerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CvscannerApplication.class, args);
	}
	
	@RestController
	public class HealthController {
	    @GetMapping("/api/health")
	    public Map<String, Object> health() {
	        return Map.of(
	            "status", "ok",
	            "service", "cv-scanner-api",
	            "ts", Instant.now().toString()
	        );
	    }
	}


}
