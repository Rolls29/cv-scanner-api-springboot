package com.example.cvscanner.dto;

import java.util.List;

public record KeywordSearchResponse(
	    int page,
	    int pageSize,
	    long totalItems,
	    int totalPages,
	    List<KeywordResponse> items
	) {}
