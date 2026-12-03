package com.kelvin.data_indexing.repositories;

import com.kelvin.data_indexing.entities.KnowledgeDocument;

import java.util.Optional;

public interface KnowledgeDocumentStore {
    KnowledgeDocument save(KnowledgeDocument document);

    Optional<KnowledgeDocument> finById(Long id);
}
