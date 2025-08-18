package com.san.ai.spring.service;


import java.io.InputStream;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PdfService {
    
    private final VectorStoreService vectorStoreService;
    
    public PdfService(VectorStoreService vectorStoreService) {
        this.vectorStoreService = vectorStoreService;
    }

    public void processPdf(MultipartFile file) throws Exception {
        // Extract text from the PDF

        System.out.println("Vector store now contains " + vectorStoreService.getDocumentCount() + " documents.");
        String pdfText = extractTextFromPdf(file);

        // In a real system, you might split the text into chunks and compute embeddings using an AI API.
        // For simplicity, we simulate one embedding for the entire document.
        float[] dummyEmbedding = computeDummyEmbedding(pdfText);

        // Save the document's embedding and content in the in-memory vector store.
        vectorStoreService.addDocument("doc-" + file.getOriginalFilename(), dummyEmbedding, pdfText);
        System.out.println("Vector store now contains " + vectorStoreService.getDocumentCount() + " documents.");
    }
    
    public void processPdf(Resource resource, String docId) throws Exception {
        try (InputStream is = resource.getInputStream();
             PDDocument document = PDDocument.load(is)) {
            PDFTextStripper stripper = new PDFTextStripper();
            String pdfText = stripper.getText(document);
            float[] dummyEmbedding = computeDummyEmbedding(pdfText);
            vectorStoreService.addDocument(docId, dummyEmbedding, pdfText);
            System.out.println("Vector store now contains " + vectorStoreService.getDocumentCount() + " documents.");
        }
    }
    
    private String extractTextFromPdf(MultipartFile file) throws Exception {
        try (InputStream is = file.getInputStream();
             PDDocument document = PDDocument.load(is)) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }
    
    // For demonstration, this dummy embedding function simply returns a constant vector.
    private float[] computeDummyEmbedding(String text) {
        int dummy = text.length(); // use text to avoid lint warning
        // In a real scenario, call an embedding model (e.g., OpenAI API)
        return new float[] { 0.1f, 0.2f, 0.3f };
    }
}