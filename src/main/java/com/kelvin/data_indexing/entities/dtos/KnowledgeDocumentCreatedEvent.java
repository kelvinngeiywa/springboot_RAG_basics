package com.kelvin.data_indexing.entities.dtos;

public record KnowledgeDocumentCreatedEvent(
        Long documentId
) {
    public static KnowledgeDocumentCreatedEvent from(KnowledgeDocumentCreated created){
        return new KnowledgeDocumentCreatedEvent(created.documentId());

    }
}
