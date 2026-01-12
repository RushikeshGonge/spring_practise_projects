
package com.app;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.mongodb.atlas.MongoDBAtlasVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class VectorConfig {

    @Value("classpath:/source_template.xlsx")
    private Resource resource;

    @Bean
    public VectorStore mongoVectorStore(MongoTemplate mongoTemplate,EmbeddingModel embeddingModel) {
        MongoDBAtlasVectorStore vectorStore = MongoDBAtlasVectorStore
        		.builder(mongoTemplate, embeddingModel)
                .build();

        long existing = mongoTemplate.getCollection("vector_store").countDocuments();
        if (existing == 0) {
            System.out.println("Creating MongoDB Atlas vector store and ingesting documents...");
            TikaDocumentReader reader = new TikaDocumentReader(resource);
            List<Document> documents = reader.get();
            vectorStore.add(documents); 
        } else {
            System.out.println("MongoDB Atlas vector store already initialized.");
        }
        return vectorStore;
    }
}
