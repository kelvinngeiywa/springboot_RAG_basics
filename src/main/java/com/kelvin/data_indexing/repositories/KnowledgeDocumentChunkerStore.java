package com.kelvin.data_indexing.repositories;

import com.kelvin.data_indexing.entities.KnowledgeDocumentChunk;

public interface KnowledgeDocumentChunkerStore {
    KnowledgeDocumentChunk save(KnowledgeDocumentChunk documentChunk);

}
