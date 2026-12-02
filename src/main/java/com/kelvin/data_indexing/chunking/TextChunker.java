package com.kelvin.data_indexing.chunking;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TextChunker {
    private static final int max_chunk=500;

    public List<String> chunk(String text){

        if(text == null || text.isBlank()){
            return List.of();
        }

        String[] paragraphs=text.split("\\R\\s*\\R");

        List<String> chunks=new ArrayList<>();

        for(String paragraph:paragraphs){
            appendParagraph(chunks,paragraph.strip());
        }

        return chunks;

    }


    private void appendParagraph(List<String> chunks,String paragraph){
        if(paragraph.isEmpty()){
            return;
        }

        if(paragraph.length() > max_chunk){
            splitLongParagraph(chunks,paragraph);
            return;
        }

        chunks.add(paragraph);

    }

    private void splitLongParagraph(List<String> chunks, String paragraph){
        int start=0;
        while (start < paragraph.length()){
            int end=Math.min(start + max_chunk,paragraph.length());
            chunks.add(paragraph.substring(start,end));
            start=end;
        }

    }
}
