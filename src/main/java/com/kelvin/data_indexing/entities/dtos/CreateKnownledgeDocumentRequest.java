package com.kelvin.data_indexing.entities.dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateKnownledgeDocumentRequest(
        @NotBlank String title,
        @NotBlank String content
) {
}
