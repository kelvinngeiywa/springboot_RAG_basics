package com.kelvin.data_indexing.entities.dtos;

import jakarta.validation.constraints.NotBlank;

import java.util.Map;

public record CreateKnowledgeDocumentRequest(
        @NotBlank String title,
        @NotBlank String content,
        Map<String,String> metadata
) {
    public CreateKnowledgeDocumentRequest {
        metadata=metadata == null ? Map.of(): Map.copyOf(metadata);
    }
}
