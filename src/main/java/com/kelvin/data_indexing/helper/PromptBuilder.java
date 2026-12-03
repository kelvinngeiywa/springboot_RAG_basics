package com.kelvin.data_indexing.helper;

import dev.langchain4j.model.input.PromptTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class PromptBuilder {

    private static final PromptTemplate promptTemplate= PromptTemplate.from(
            """
                    You are an assistant for knowledge base.
                    Answer only using the context below.
                    If the answer is not present in the context, say you do not know.
                    
                    Context:
                    {{context}}
                    
                    User question:
                    {{question}}
                    
                    Answer:
                    """
    );

    public String build(String question, List<String> contextChunks){

        StringBuilder prompt= new StringBuilder();

        for (int i=0; i<contextChunks.size(); i++){
            prompt.append("\n[")
                    .append(i+1)
                    .append("] ")
                    .append(contextChunks.get(i));
        }

        return promptTemplate.apply(
                Map.of(
                        "context",prompt.toString(),
                        "question",question

                )
        ).text();

//        prompt.append("\n\nUser question:\n");
//        prompt.append(question);
//        prompt.append("\n\nAnswer:");
//
//        return prompt.toString();

    }

    private String formatContext(List<String> contextChunks){
        StringBuilder builder= new StringBuilder();

        for (int i=0; i<contextChunks.size(); i++){
            builder.append("\n[")
                    .append(i+1)
                    .append("] ")
                    .append(contextChunks.get(i));
        }

        return builder.toString();


    }
}
