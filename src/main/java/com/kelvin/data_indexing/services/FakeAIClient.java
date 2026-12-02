package com.kelvin.data_indexing.services;

import com.kelvin.data_indexing.repositories.AiClient;
import org.springframework.stereotype.Service;

@Service
public class FakeAIClient implements AiClient {
    @Override
    public String ask(String prompt) {
        return """
               Fake AI response.In a real system, this prompt will be sent to an LLM provider.
               """;
    }
}
