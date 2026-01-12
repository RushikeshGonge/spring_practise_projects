package com.app;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class RagConfig {

    @Value("classpath:source_template_102625.xlsx")
    private Resource excelResource;

  
    @Bean
    public SimpleVectorStore vectorStore(EmbeddingModel embeddingModel) {
      
        File vectorStoreFile = new File("src/main/resources/vector_store.json");

        SimpleVectorStore vectorStore = SimpleVectorStore.builder(embeddingModel).build();

        if (vectorStoreFile.exists()) {
            System.out.println("Vector DB file already exists. Loading from file...");
            vectorStore.load(vectorStoreFile);
        } else {
            System.out.println("Vector DB file does not exist. Creating from Excel...");
            List<Document> documents = readExcelToDocuments(excelResource);
            vectorStore.add(documents);
            vectorStore.save(vectorStoreFile);
            System.out.println("Vector DB created and saved to " + vectorStoreFile.getAbsolutePath());
        }

        return vectorStore;
    }

    private List<Document> readExcelToDocuments(Resource resource) {
        List<Document> documents = new ArrayList<>();

        try (InputStream is = resource.getInputStream();
             Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            
            int firstRow = sheet.getFirstRowNum();
            int lastRow = sheet.getLastRowNum();


            for (int i = firstRow + 1; i <= lastRow; i++) { 
                Row row = sheet.getRow(i);
                if (row == null) continue; 

                String clientName   = getCellValue(row.getCell(0));
                String clientId     = getCellValue(row.getCell(1));
                String role         = getCellValue(row.getCell(2));
                String domain       = getCellValue(row.getCell(3));
                String skills       = getCellValue(row.getCell(4));
                String difficulty   = getCellValue(row.getCell(5));
                String questionType = getCellValue(row.getCell(6));
                String idealAnswer  = getCellValue(row.getCell(7));
                String refQuestion  = getCellValue(row.getCell(8));
                String recommendation = getCellValue(row.getCell(9));
                String mappedJDDesc = getCellValue(row.getCell(10));

                if (isBlank(refQuestion) && isBlank(idealAnswer) && isBlank(mappedJDDesc)) {
                    continue;
                }

                StringBuilder content = new StringBuilder();
                content.append("Client Name: ").append(clientName).append("\n");
                content.append("Client ID: ").append(clientId).append("\n");
                content.append("Role: ").append(role).append("\n");
                content.append("Domain: ").append(domain).append("\n");
                content.append("Skills: ").append(skills).append("\n");
                content.append("Difficulty: ").append(difficulty).append("\n");
                content.append("Question Type: ").append(questionType).append("\n");
                content.append("Reference Question: ").append(refQuestion).append("\n");
                content.append("Ideal Answer: ").append(idealAnswer).append("\n");
                content.append("Recommendation: ").append(recommendation).append("\n");
                content.append("Mapped JD Description: ").append(mappedJDDesc).append("\n");

                // Metadata (for filtering later if needed)
                Map<String, Object> metadata = new HashMap<>();
                metadata.put("clientName", clientName);
                metadata.put("clientId", clientId);
                metadata.put("role", role);
                metadata.put("domain", domain);
                metadata.put("skills", skills);
                metadata.put("difficulty", difficulty);
                metadata.put("questionType", questionType);

                Document document = new Document(content.toString(), metadata);
                documents.add(document);
            }

        } catch (IOException e) {
            throw new RuntimeException("Error while reading Excel file", e);
        }

        System.out.println("Total Excel rows converted to Documents: " + documents.size());
        return documents;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> Double.toString(cell.getNumericCellValue());
            case BOOLEAN -> Boolean.toString(cell.getBooleanCellValue());
            case FORMULA -> {
                try {
                    yield cell.getStringCellValue();
                } catch (IllegalStateException ex) {
                    yield Double.toString(cell.getNumericCellValue());
                }
            }
            default -> "";
        };
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}