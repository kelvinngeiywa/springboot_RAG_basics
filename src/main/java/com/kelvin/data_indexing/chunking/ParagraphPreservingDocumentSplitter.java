package com.kelvin.data_indexing.chunking;

import com.kelvin.data_indexing.repositories.DocumentChunker;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.document.splitter.DocumentByCharacterSplitter;
import dev.langchain4j.data.segment.TextSegment;

import java.util.ArrayList;
import java.util.List;

public class ParagraphPreservingDocumentSplitter implements DocumentChunker {
    private final DocumentSplitter documentSplitter;

    public ParagraphPreservingDocumentSplitter(int maxSegmentSizeInChars){
        this.documentSplitter=new DocumentByCharacterSplitter(maxSegmentSizeInChars,0);

    }
    @Override
    public List<String> chunk(String text) {
        return List.of();
    }

    List<TextSegment> split(Document document){
        if(document == null || document.text() == null || document.text().isBlank()){
            return List.of();
        }

        String[] paragraphs=document.text().split("\\R\\s*\\R");
        List<TextSegment> segments=new ArrayList<>();

        int index=0;

        for(String paragraph:paragraphs){
            String normalized=paragraph.strip();

            if(normalized.isEmpty()){
                continue;
            }

            List<TextSegment> paragraphSegments= documentSplitter.split(Document.from(normalized));

            for(TextSegment paragraphSegment:paragraphSegments){
                Metadata metadata= document.metadata().copy().put("index",String.valueOf(index++));
                segments.add(TextSegment.from(paragraphSegment.text(),metadata));
            }
        }
        return segments;
    }
}
