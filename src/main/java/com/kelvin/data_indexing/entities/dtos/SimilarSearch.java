package com.kelvin.data_indexing.entities.dtos;

public record SimilarSearch(
        Long id,
        Long documentId,
        Integer chunkIndex,
        String chunkText,
        Double distance
) {
}
