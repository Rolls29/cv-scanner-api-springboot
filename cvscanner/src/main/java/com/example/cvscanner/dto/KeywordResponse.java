package com.example.cvscanner.dto;

import java.time.Instant;

public record KeywordResponse(
    Long keywordId,
    String keywordPhrase,
    boolean keywordIsActive,
    Instant createdAt,
    Instant updatedAt
) {}
