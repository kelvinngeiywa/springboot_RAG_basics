package com.kelvin.data_indexing.repositories;

import com.kelvin.data_indexing.entities.dtos.EmbeddingVector;

public interface EmbeddingPort {
    EmbeddingVector embedVector(String text);
}
