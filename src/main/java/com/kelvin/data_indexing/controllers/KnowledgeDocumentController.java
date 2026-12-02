package com.kelvin.data_indexing.controllers;

import com.kelvin.data_indexing.entities.dtos.CreateKnowledgeDocumentResponse;
import com.kelvin.data_indexing.entities.dtos.CreateKnownledgeDocumentRequest;
import com.kelvin.data_indexing.services.KnowledgeDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/documents")
@RequiredArgsConstructor
public class KnowledgeDocumentController {

    private final KnowledgeDocumentService knowledgeDocumentService;

    @PostMapping

    public ResponseEntity<CreateKnowledgeDocumentResponse> createDocuemnt(
            @RequestBody CreateKnownledgeDocumentRequest knownledgeDocumentRequest
            ){
        var results= knowledgeDocumentService.createKnowledgeDocument(knownledgeDocumentRequest);

//        CreateKnowledgeDocumentResponse response= ;
        var response= new CreateKnowledgeDocumentResponse(results);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }


}
