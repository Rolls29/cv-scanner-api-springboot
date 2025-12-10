package com.example.cvscanner.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class NameHeuristicExtractor {

	public String extractName(String text, String email) {
		String[] lines = text.split("\n");
		for (int i = 0; i < Math.min(10, lines.length); i++) {
			String line = lines[i].trim();
			if (!line.isEmpty()) {
				// Skip lines that are likely not names (e.g., contain years, parentheses, or
				// known keywords)
				// this is a special case for my cv only. this wont work on others cv
				if (line.matches(".*\\d{4}.*") || line.contains("(") || line.contains(")") || line.contains("SUMMARY")
						|| line.contains("EDUCATION") || line.contains("TECHNICAL SKILLS")) {
					continue;
				}

				// Look for 2-4 capitalized tokens
				String[] tokens = line.split("\\s+");
				List<String> capitalizedTokens = Arrays.stream(tokens).filter(t -> t.matches("[A-Z][a-zA-Z]*"))
						.collect(Collectors.toList());

				if (capitalizedTokens.size() >= 2 && capitalizedTokens.size() <= 4) {
					return String.join(" ", capitalizedTokens);
				}
			}
		}

		// Fallback: derive from email's local part 
		if (email != null) {
			String localPart = email.split("@")[0];
			String filteredLocalPart = localPart.replaceAll("[0-9]", "");
			return Arrays.stream(filteredLocalPart.split("[.\\-_]"))
					.map(t -> t.substring(0, 1).toUpperCase() + t.substring(1).toLowerCase())
					.collect(Collectors.joining(" "));
		}
		return "Unknown";

	}

}
