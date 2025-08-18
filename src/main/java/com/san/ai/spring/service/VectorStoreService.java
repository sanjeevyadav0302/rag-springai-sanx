package com.san.ai.spring.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.san.ai.spring.model.DocumentVector;

@Service
public class VectorStoreService {

    // Simple in-memory store for the sake of demonstration.
    private final List<DocumentVector> vectorStore = new ArrayList<>();

    public void addDocument(String docId, float[] embedding, String content) {
        vectorStore.add(new DocumentVector(docId, embedding, content));
    }

    // A simple dummy search that returns documents if the content contains the query keyword.
    public List<DocumentVector> search(String query) {
        return vectorStore.stream()
                .filter(doc -> doc.getContent().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    public long getDocumentCount() {
        return vectorStore.size(); // or your internal storage size
    }
}
