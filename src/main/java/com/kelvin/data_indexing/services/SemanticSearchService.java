package com.kelvin.data_indexing.services;

import com.kelvin.data_indexing.entities.dtos.QuestionAnswerResponse;
import com.kelvin.data_indexing.helper.PromptBuilder;
import com.kelvin.data_indexing.repositories.AiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SemanticSearchService {
    private static final int TOP_K=3;

    private final RetrievalService retrievalService;
    private final PromptBuilder promptBuilder;
    private final AiClient aiClient;

    public QuestionAnswerResponse askQuestion(String question){
        List<String> contextChunks= retrievalService.retrieveRelevantChunks(question,TOP_K);

        String prompt=promptBuilder.build(question,contextChunks);

        String answer= aiClient.ask(prompt);

        return new QuestionAnswerResponse(
                question,answer,contextChunks
        );
    }
}
