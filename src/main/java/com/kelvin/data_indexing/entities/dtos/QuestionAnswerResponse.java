package com.kelvin.data_indexing.entities.dtos;

import java.util.List;

public record QuestionAnswerResponse(
        String question,
        String answer,
        List<String> relevantChunks
) {
}
