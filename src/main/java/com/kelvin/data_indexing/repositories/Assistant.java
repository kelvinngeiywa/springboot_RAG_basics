package com.kelvin.data_indexing.repositories;

import dev.langchain4j.service.SystemMessage;

public interface Assistant {
    @SystemMessage("You are a helpful backend assistant.")
    String chat(String userMessage);
}
