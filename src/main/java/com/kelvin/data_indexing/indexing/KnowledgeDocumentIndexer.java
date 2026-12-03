package com.kelvin.data_indexing.indexing;

import com.kelvin.data_indexing.chunking.TextChunker;
import com.kelvin.data_indexing.entities.KnowledgeDocument;
import com.kelvin.data_indexing.entities.KnowledgeDocumentChunk;
import com.kelvin.data_indexing.entities.dtos.EmbeddingVector;
import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreatedEvent;
import com.kelvin.data_indexing.entities.enums.IndexStatus;
import com.kelvin.data_indexing.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class KnowledgeDocumentIndexer {

    private final KnowledgeDocumentStore documentStore;
    private final KnowledgeDocumentChunkerStore documentChunkerStore;
    private final DocumentChunker documentChunker;
    private final EmbeddingPort embeddingPort;


    @Transactional
    public void indexing(Long documentId){


        KnowledgeDocument document= documentStore.finById(documentId).orElseThrow();
        document.setIndexStatus(IndexStatus.INDEXING);

        List<String> chunks= documentChunker.chunk(document.getContent());

        int index=0;

        for (String chunkText: chunks){
            EmbeddingVector embedding = embeddingPort.embedVector(chunkText);

            KnowledgeDocumentChunk documentChunk=
                    KnowledgeDocumentChunk.builder()
                            .documentId(document.getId())
                            .chunkIndex(index++)
                            .chunkText(chunkText)
                            .embedding(embedding.values())
                            .embeddingModel(embedding.modelName())
                            .build();

            documentChunkerStore.save(documentChunk);
        }

        document.setIndexStatus(IndexStatus.INDEXED);

    }
}
