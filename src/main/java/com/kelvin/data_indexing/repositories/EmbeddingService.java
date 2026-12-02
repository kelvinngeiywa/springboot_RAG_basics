package com.kelvin.data_indexing.repositories;

public interface EmbeddingService {
    float[] generateEmbeddings(String text);
    String modelName();
}
