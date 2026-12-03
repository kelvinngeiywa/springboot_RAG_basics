package com.kelvin.data_indexing.entities.dtos;

public record EmbeddingVector(
        float[] values,
        String modelName
) {
}
