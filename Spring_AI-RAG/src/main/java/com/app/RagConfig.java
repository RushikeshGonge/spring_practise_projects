package com.app;

import java.io.File;
import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;



@Configuration
public class RagConfig {
	@Value("classpath:/source_template.xlsx")
	private Resource resource;
	
	@Bean
	public SimpleVectorStore createVectorStore(EmbeddingModel embeddingModel) {
		
		SimpleVectorStore vectorStore=SimpleVectorStore.builder(embeddingModel).build();
		
		File vectorStoreFile=new File("C:\\Users\\RG121906\\OneDrive - Zensar Technologies Ltd\\Documents\\SpringBoot\\Spring_AI-RAG\\src\\main\\resources\\vector_store.json");
		
		if(vectorStoreFile.exists()) {
			System.out.println("Loading the vector file");
			vectorStore.load(vectorStoreFile);
		}
		else {
			System.out.println("Creating vector db file");
			TextReader textReader=new TextReader(resource);
			textReader.getCustomMetadata().put("file_name", "source_template.xlsx");
			
			List<Document> documents=textReader.get();
			vectorStore.add(documents);
			vectorStore.save(vectorStoreFile);
			
		}
		return vectorStore;
	}

}
