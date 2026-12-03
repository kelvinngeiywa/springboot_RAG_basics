package com.kelvin.data_indexing.entities.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateKnowledgeDocumentResponse(
        @Schema(example = "1",description = "Generated document identifier")
        Long id
) {
}
