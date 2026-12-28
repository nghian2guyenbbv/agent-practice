package com.javatechie.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class RAGSampleDataLoader implements ApplicationRunner {

    private final VectorStore vectorStore;

    public RAGSampleDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(ApplicationArguments args) {
        List<Document> docs = List.of(
                new Document("Connect is the internal platform used by employees to manage projects and time sheets.",
                        Map.of("source", "sample")),
                new Document("Employees get 20 days of paid annual leave per year, requested via the Connect portal.",
                        Map.of("source", "sample")),
                new Document("Support tickets for Connect are triaged within one business day.",
                        Map.of("source", "sample")));
        vectorStore.add(docs);
    }
}
