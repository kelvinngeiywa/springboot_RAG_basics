package com.kelvin.data_indexing.indexing;

import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class KnowledgeDocumentCreatedListener {
    private final KnowledgeDocumentIndexer indexer;

    @Transactional
    @EventListener
    public void handle(KnowledgeDocumentCreatedEvent createdEvent){
        indexer.indexing(createdEvent.documentId());

    }
}
