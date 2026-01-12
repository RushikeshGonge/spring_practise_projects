
package com.app.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class VectorController {

    private final ChatClient chatClient;

    public VectorController(ChatClient.Builder builder, VectorStore vectorStore) {
        // Build a default SearchRequest for the advisor (configure once)
        SearchRequest defaultSearch = SearchRequest.builder()
                .topK(4)                 // number of documents to retrieve
//                .similarityThreshold(0.75) // adjust for precision/recall (double OK)
                .build();

        this.chatClient = builder
                .defaultAdvisors(
                        QuestionAnswerAdvisor.builder(vectorStore)
                                .searchRequest(defaultSearch)
                                .build()
                )
                .build();
    }

    @GetMapping("/ask/{prompt}")
    public ResponseEntity<String> ask(@PathVariable String prompt) {
        String answer = chatClient
                .prompt(prompt)
                .call()
                .content();
        return ResponseEntity.ok(answer);
    }
}
