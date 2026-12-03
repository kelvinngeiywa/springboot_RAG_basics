package com.kelvin.data_indexing.repositories;

import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreated;
import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreatedEvent;

public interface KnowledgeDocumentEventPort {
    void publish(KnowledgeDocumentCreated createdEvent);
}
