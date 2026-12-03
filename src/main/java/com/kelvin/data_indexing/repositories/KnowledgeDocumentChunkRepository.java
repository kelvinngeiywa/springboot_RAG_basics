package com.kelvin.data_indexing.repositories;

import com.kelvin.data_indexing.entities.KnowledgeDocumentChunk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface KnowledgeDocumentChunkRepository extends JpaRepository<KnowledgeDocumentChunk,Long> {
    List<KnowledgeDocumentChunk> findByDocumentIdOrderByChunkIndexAsc(Long documentId);

    @Query(
            value =
                    """
        SELECT id,document_id AS documentId, chunk_index AS chunkIndex, chunk_text AS chunkText,
        embedding <-> CAST(:embedding AS vector) AS distance
       FROM knowledge_document_chunk c
       JOIN knowledge_document d ON d.id = c.document_id
       WHERE (:keywordQuery IS NULL 
            OR to_tsvector('english',c.chunk_text) @@ websearch_to_tsquery('english', :keywordQuery))
         AND (:metadataFilter IS NULL
           OR d.metadata @> CAST(:metadataFilter AS jsonb))
       )
       ORDER BY
           CASE 
               WHEN :keywordQuery IS NULL THEN 0
               ELSE ts_rank_cd(
                    to_tsvector('english',c.chunk_text),
                    websearch_to_tsquery('english', :keywordQuery)
               )
          END DESC ,
           c.embedding <-> CAST(:embedding AS vector)
           c.id
       LIMIT :limit
        
""", nativeQuery = true
    )
    List<SimilarChunkProjection> searchTopK(
            @Param("embedding") String embedding,
            @Param("limit") int limit
    );

    void deleteByDocumentId(Long documentId);
}
