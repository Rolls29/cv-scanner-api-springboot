package com.example.cvscanner.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class TextNormalizer {
	public String normalizeText(String raw) {
	    if (raw == null) return "";
	    
	    // always lowercase
	    String normalized = raw.toLowerCase();
	    normalized = normalized.replaceAll("\\s+", " ");
	    normalized = normalized.replaceAll("[^a-zA-Z0-9+#\\-.@\\s]", "");
	    return normalized.trim();
	}



	public Map<String, Integer> countKeywordOccurrences(String normalizedText, List<String> activeKeywordPhrases) {
	    Map<String, Integer> counts = new HashMap<>();

	    // convert my text to lowercase
	    String lowerText = normalizedText.toLowerCase();

	    for (String phrase : activeKeywordPhrases) {
	        // convert phrase to lowercase for matching
	        String lowerPhrase = phrase.toLowerCase();

	        String regex = "\\b" + Pattern.quote(lowerPhrase) + "\\b";

	        Pattern pattern = Pattern.compile(regex);
	        Matcher matcher = pattern.matcher(lowerText);

	        int count = 0;
	        while (matcher.find()) {
	            count++;
	        }

	        if (count > 0) {
	            counts.put(phrase, count);  
	            log.info("Found {} occurrences of keyword: {}", count, phrase);
	        }
	    }

	    log.info("Keyword occurrence counts: {}", counts);
	    return counts;
	}
}
