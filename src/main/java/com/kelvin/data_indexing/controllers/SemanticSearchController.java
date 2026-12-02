package com.kelvin.data_indexing.controllers;

import com.kelvin.data_indexing.entities.dtos.AskQuestionDTO;
import com.kelvin.data_indexing.entities.dtos.QuestionAnswerResponse;
import com.kelvin.data_indexing.services.SemanticSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class SemanticSearchController {
    private final SemanticSearchService semanticSearchService;

    @PostMapping
    public ResponseEntity<QuestionAnswerResponse> askQuestion(
            @RequestBody AskQuestionDTO askQuestionDTO
            ){
        var results= semanticSearchService.askQuestion(askQuestionDTO.question());
        return ResponseEntity.status(HttpStatus.OK).body(results);

    }
}
