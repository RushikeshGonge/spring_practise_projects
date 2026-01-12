package com.app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ask")
public class AIController {
	private ChatClient chatClient;
	
	public AIController(OllamaChatModel ollamaModel, ListOutputConverter listOutputConverter) {
		// TODO Auto-generated constructor stub
		this.chatClient = ChatClient.create(ollamaModel);
		this.listOutputConverter = listOutputConverter;
	}
	
	@GetMapping("/prompt/{prompt}")
	public ResponseEntity<String> getInfo(@PathVariable("prompt") String prompt)
	{
		String response = chatClient.prompt(prompt).call().content();
		return new ResponseEntity<String>(response,HttpStatus.OK);
	}
	
	@GetMapping("/country/{country}")
	public ResponseEntity<String> getCountryInfo(@PathVariable("country")String countryName){
		
		String userPrompt = """
				What is capital and population of {country }
				""" ;
		
		PromptTemplate promptTemplate = new PromptTemplate(userPrompt) ;
		
		Prompt prompt = promptTemplate.create(Map.of("country", countryName));
		
		String response = chatClient.prompt(prompt).call().content() ;
		
		return new ResponseEntity<String>(response,HttpStatus.OK);
		
	}
	
	private ListOutputConverter listOutputConverter;
	
	@GetMapping("/country/list/{country}")
	public ResponseEntity<List<String>> getCountryData(@PathVariable("country") String countryName)
	{
		String userPrompt = """
				What is the capital and population of {country}{format}
				""";
		PromptTemplate promptTemplate = new PromptTemplate(userPrompt);
		Prompt prompt = promptTemplate.create(Map.of("country",countryName,"format",listOutputConverter));
		String response = chatClient.prompt(prompt).call().content();
		
		List<String> listResponse = listOutputConverter.convert(response);
		
		return new ResponseEntity<List<String>>(listResponse,HttpStatus.OK);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
