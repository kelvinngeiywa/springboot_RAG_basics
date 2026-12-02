package com.kelvin.data_indexing.repositories;

import com.kelvin.data_indexing.entities.KnowledgeDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KnowledgeDocumentRepository extends JpaRepository<KnowledgeDocument,Long> {
}
