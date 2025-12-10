package com.example.cvscanner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateKeywordRequest(
    @NotBlank @Size(max = 255) String keywordPhrase,
    Boolean keywordIsActive
) {}
