package com.san.ai.spring.model;

public class DocumentVector {
    private String docId;
    private float[] embedding;
    private String content;

    public DocumentVector(String docId, float[] embedding, String content) {
        this.docId = docId;
        this.embedding = embedding;
        this.content = content;
    }

    public String getDocId() {
        return docId;
    }

    public float[] getEmbedding() {
        return embedding;
    }

    public String getContent() {
        return content;
    }
}


