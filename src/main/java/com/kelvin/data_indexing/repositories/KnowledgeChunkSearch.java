package com.kelvin.data_indexing.repositories;

import com.kelvin.data_indexing.entities.dtos.SimilarSearch;

import java.util.List;

public interface KnowledgeChunkSearch {
    List<SimilarSearch> searchTopK(String embedding,String keyWordQuery,String metadataFilter,int limit);
}
