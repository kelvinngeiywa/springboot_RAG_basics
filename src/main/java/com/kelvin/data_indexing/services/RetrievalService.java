package com.kelvin.data_indexing.services;

import com.kelvin.data_indexing.helper.VectorFormatter;
import com.kelvin.data_indexing.repositories.EmbeddingService;
import com.kelvin.data_indexing.repositories.KnowledgeDocumentChunkRepository;
import com.kelvin.data_indexing.repositories.SimilarChunkProjection;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RetrievalService {
    private final EmbeddingService embeddingService;

    private final KnowledgeDocumentChunkRepository documentChunkRepository;

    private final VectorFormatter vectorFormatter;

    public List<String> retrieveRelevantChunks(String question,int topK){
        float[] questionEmbedding= embeddingService.generateEmbeddings(question);

        String vector= vectorFormatter.toPGVector(questionEmbedding);

        List<SimilarChunkProjection> results=documentChunkRepository.searchTopK(vector,topK);

        return results.stream().map(SimilarChunkProjection::getChunkText).toList();

    }
}
