package com.kelvin.data_indexing.services;

import com.kelvin.data_indexing.entities.KnowledgeDocument;
import com.kelvin.data_indexing.entities.dtos.CreateKnowledgeDocumentRequest;
import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreated;
import com.kelvin.data_indexing.entities.dtos.KnowledgeDocumentCreatedEvent;
import com.kelvin.data_indexing.entities.enums.IndexStatus;
import com.kelvin.data_indexing.repositories.KnowledgeDocumentEventPort;
import com.kelvin.data_indexing.repositories.KnowledgeDocumentStore;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KnowledgeDocumentService {
//    private final KnowledgeDocumentRepository knowledgeDocumentRepository;
//    private final ApplicationEventPublisher eventPublisher;

    private final KnowledgeDocumentStore documentStore;
    private final KnowledgeDocumentEventPort documentEventPort;


    @Transactional
    public Long createKnowledgeDocument(CreateKnowledgeDocumentRequest knownledgeDocumentRequest){
        KnowledgeDocument document= KnowledgeDocument.builder()
                .title(knownledgeDocumentRequest.title())
                .content(knownledgeDocumentRequest.content())
                .metadata(knownledgeDocumentRequest.metadata())
                .indexStatus(IndexStatus.PENDING)
                .build();

        KnowledgeDocument savedKnowledge= documentStore.save(document);

        documentEventPort.publish(new KnowledgeDocumentCreated(savedKnowledge.getId()));

        return savedKnowledge.getId();

    }
}
