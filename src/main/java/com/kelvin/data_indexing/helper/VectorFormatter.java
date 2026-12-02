package com.kelvin.data_indexing.helper;

import org.springframework.stereotype.Component;

@Component
public class VectorFormatter {
    public String toPGVector(float[] embedding){
        StringBuilder builder=new StringBuilder("[");

        for (int i=0; i<embedding.length;i++){
            builder.append(embedding[i]);

            if(i< embedding.length - 1){
                builder.append(",");
            }
        }

        builder.append("]");

        return builder.toString();

    }
}
