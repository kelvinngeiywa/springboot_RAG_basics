package com.kelvin.data_indexing.entities.dtos;

import jakarta.validation.constraints.NotBlank;

public record AskQuestionDTO(
        @NotBlank String question
) {
}
