package com.kelvin.data_indexing.repositories;

public interface SimilarChunkProjection {
    Long getId();
    Long getDocumentId();
    Integer getChunkIndex();
    String getChunkText();
    Double getDistance();
}
