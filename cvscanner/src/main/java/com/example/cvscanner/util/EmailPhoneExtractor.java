package com.example.cvscanner.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Slf4j
public class EmailPhoneExtractor {
	private static final Pattern PHONE_PATTERN = Pattern.compile("(\\+?\\d[\\d\\s\\-\\(\\)]*){8,}\\d");

	public Optional<String> extractEmail(String text) {
		String emailRegex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
		Pattern pattern = Pattern.compile(emailRegex);
		Matcher matcher = pattern.matcher(text);
		return matcher.find() ? Optional.of(matcher.group()) : Optional.empty();
	}

	public Optional<String> extractPhone(String text) {
		Matcher matcher = PHONE_PATTERN.matcher(text);
		if (matcher.find()) {
			String phone = matcher.group();
			log.info("Extracted phone: {}", phone);
			return Optional.of(phone);
		} else {
			log.info("No phone found in text");
			return Optional.empty();
		}
	}
}
