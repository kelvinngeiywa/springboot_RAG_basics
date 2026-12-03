package com.kelvin.data_indexing.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.kelvin.data_indexing.entities.dtos.SimilarSearch;
import com.kelvin.data_indexing.helper.VectorFormatter;
import com.kelvin.data_indexing.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RetrievalService {

    private final EmbeddingPort embeddingPort;
    private final KnowledgeChunkSearch chunkSearch;
    private final VectorFormatter vectorFormatter;
    private final ObjectMapper objectMapper;


    public List<String> retrieveRelevantChunks(
            String question,int topK,String keywordQuery,Map<String,String> metadataFilters
    ){
        float[] questionEmbedding= embeddingPort.embedVector(question).values();

        String vector= vectorFormatter.toPGVector(questionEmbedding);

        String metadataFilterJson= toMetadataFilter(metadataFilters);


        List<SimilarSearch> results= chunkSearch.searchTopK(vector,normalizeKeywordQuery(keywordQuery),
                metadataFilterJson,topK);

        return results.stream().map(SimilarSearch::chunkText).toList();

    }

    private String toMetadataFilter(Map<String,String> metadataFilters){

        if(metadataFilters == null || metadataFilters.isEmpty()){
            return null;
        }

        try {
            return objectMapper.writeValueAsString(metadataFilters);
        }
        catch (Exception exception){
            throw new IllegalArgumentException("Unable to serialize metadata filters",exception);
        }

    }

    private String normalizeKeywordQuery(String keywordQuery){
        if(keywordQuery == null || keywordQuery.isBlank()){
            return null;
        }

        return keywordQuery;

    }
}
