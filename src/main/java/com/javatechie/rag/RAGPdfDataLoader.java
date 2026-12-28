package com.javatechie.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

/** Loads the employee handbook PDF into the vector store when the file is present on the classpath. */
@Component
public class RAGPdfDataLoader implements ApplicationRunner {

    private final VectorStore vectorStore;

    @Value("classpath:javatechie_employee_handbook_rag_demo.pdf")
    private Resource pdf;

    public RAGPdfDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!pdf.exists()) {
            return;
        }
        List<Document> pages = new PagePdfDocumentReader(pdf).get();
        vectorStore.add(new TokenTextSplitter().apply(pages));
    }
}
