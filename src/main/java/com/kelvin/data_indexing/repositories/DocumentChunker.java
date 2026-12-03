package com.kelvin.data_indexing.repositories;

import java.util.List;

public interface DocumentChunker {
    List<String> chunk(String text);
}
