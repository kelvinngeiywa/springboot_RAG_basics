package com.kelvin.data_indexing.services;

import com.kelvin.data_indexing.repositories.EmbeddingService;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class FakeEmbeddingService implements EmbeddingService {
    private static final int dimensions=1536;
    private final Random random=new Random();

    @Override
    public float[] generateEmbeddings(String text) {
        float[] vector=new float[dimensions];

        for (int i=0; i<dimensions; i++){
            vector[i]=random.nextFloat();
        }
        return vector;
    }

    @Override
    public String modelName() {
        return "kelvin-embedding-model";
    }
}
