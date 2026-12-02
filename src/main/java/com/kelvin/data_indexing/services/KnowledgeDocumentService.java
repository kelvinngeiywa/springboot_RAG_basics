package com.kelvin.data_indexing.services;

import com.kelvin.data_indexing.entities.KnowledgeDocument;
import com.kelvin.data_indexing.entities.dtos.CreateKnownledgeDocumentRequest;
import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreatedEvent;
import com.kelvin.data_indexing.entities.enums.IndexStatus;
import com.kelvin.data_indexing.repositories.KnowledgeDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KnowledgeDocumentService {
    private final KnowledgeDocumentRepository knowledgeDocumentRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public Long createKnowledgeDocument(CreateKnownledgeDocumentRequest knownledgeDocumentRequest){
        KnowledgeDocument document= KnowledgeDocument.builder()
                .title(knownledgeDocumentRequest.title())
                .content(knownledgeDocumentRequest.content())
                .indexStatus(IndexStatus.PENDING)
                .build();

        KnowledgeDocument savedKnowledge= knowledgeDocumentRepository.save(document);

        eventPublisher.publishEvent(
                new KnowledgeDocumentCreatedEvent(savedKnowledge.getId())
        );

        return savedKnowledge.getId();

    }
}
