package com.kelvin.data_indexing.entities.dtos;

import jakarta.validation.constraints.NotBlank;

import java.util.Map;

public record AskQuestionDTO(
        String question,
        String keywordQuery,
        Map<String,String> metadataFilters
) {
}
