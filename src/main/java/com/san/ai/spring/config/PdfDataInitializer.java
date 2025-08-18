package com.san.ai.spring.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import com.san.ai.spring.service.PdfService;

@Component
public class PdfDataInitializer implements CommandLineRunner {

    private final PdfService pdfService;

    public PdfDataInitializer(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Load PDF from the classpath and process it using PdfService
        Resource resource = new ClassPathResource("bami.pdf");
        pdfService.processPdf(resource, "bami.pdf");
        System.out.println("Loaded and processed sample.pdf at startup using PdfService.");
    }
}
