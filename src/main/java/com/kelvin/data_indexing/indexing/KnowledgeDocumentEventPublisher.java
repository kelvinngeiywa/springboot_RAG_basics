package com.kelvin.data_indexing.indexing;

import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreated;
import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreatedEvent;
import com.kelvin.data_indexing.repositories.KnowledgeDocumentEventPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KnowledgeDocumentEventPublisher implements KnowledgeDocumentEventPort {

    private final ApplicationEventPublisher applicationEventPublisher;


    @Override
    public void publish(KnowledgeDocumentCreated createdEvent) {
        applicationEventPublisher.publishEvent(KnowledgeDocumentCreatedEvent.from(createdEvent));
    }
}
