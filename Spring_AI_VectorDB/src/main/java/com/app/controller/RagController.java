package com.app.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rag")
public class RagController {
	private ChatClient chatCient;
//	public RagController(OllamaChatModel chatModel) {
//		// TODO Auto-generated constructor stub
//		this.chatCient=ChatClient.create(chatModel);
//	}
	
	public RagController(ChatClient.Builder builder, VectorStore vectorStore) {
		this.chatCient=builder.defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore).build()).build();
	}

	
	
	@GetMapping("/ask/{prompt}")
	public ResponseEntity<String> getInfo(@PathVariable("prompt")String prompt){
		String response=chatCient.prompt(prompt).call().content();
		return new ResponseEntity<String>(response,HttpStatus.OK);
	}
	
	
	

}
