package com.kelvin.data_indexing.indexing;

import com.kelvin.data_indexing.chunking.TextChunker;
import com.kelvin.data_indexing.entities.KnowledgeDocument;
import com.kelvin.data_indexing.entities.KnowledgeDocumentChunk;
import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreatedEvent;
import com.kelvin.data_indexing.entities.enums.IndexStatus;
import com.kelvin.data_indexing.repositories.EmbeddingService;
import com.kelvin.data_indexing.repositories.KnowledgeDocumentChunkRepository;
import com.kelvin.data_indexing.repositories.KnowledgeDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class KnowledgeDocumentCreatedListener {

    private final KnowledgeDocumentRepository knowledgeDocumentRepository;
    private final KnowledgeDocumentChunkRepository knowledgeDocumentChunkRepository;
    private final TextChunker textChunker;
    private final EmbeddingService embeddingService;

    @Transactional
    @EventListener
    public void handle(KnowledgeDocumentCreatedEvent event){
        KnowledgeDocument document= knowledgeDocumentRepository.findById(event.documentId()).orElseThrow();
        document.setIndexStatus(IndexStatus.INDEXING);

        List<String> chunks=textChunker.chunk(document.getContent());

        int index=0;

        for (String chunkText: chunks){
            float[] embedding= embeddingService.generateEmbeddings(chunkText);

            KnowledgeDocumentChunk documentChunk=
                    KnowledgeDocumentChunk.builder()
                            .documentId(document.getId())
                            .chunkIndex(index++)
                            .chunkText(chunkText)
                            .embedding(embedding)
                            .embeddingModel(embeddingService.modelName())
                            .build();

            knowledgeDocumentChunkRepository.save(documentChunk);
        }

        document.setIndexStatus(IndexStatus.INDEXED);

    }
}
