package com.chaitu.with.openai.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.chaitu.with.openai.dto.OpenAIRequest;

@Service
public  class AiService {
	
	// open ai key
	// api path
	// message
	// Output format
	
	@Value("${openai.api.key}")
	private String openApiKey;
	
	private final RestTemplate restTemplate = new RestTemplate();
	
	public Object chat(String userMessage) {
		
		String apiUrl = "https://api.openai.com/v1/chat/completions";
		
		OpenAIRequest.Message message = new OpenAIRequest.Message();	
		message.setRole("user");
		message.setContent(userMessage + ". Please return out put in the json format ");

		Map<String, String> responseTypeMap = new HashMap<String,String>();
		responseTypeMap.put("type", "json_object");

		OpenAIRequest openAIRequest = new OpenAIRequest();
		openAIRequest.setModel("gpt-4o-mini");
		openAIRequest.setMessages(List.of(message));
		openAIRequest.setResponse_format(responseTypeMap);
			
		//API Call
		
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setBearerAuth(openApiKey);
		
		HttpEntity<OpenAIRequest> entity = new HttpEntity<>(openAIRequest, headers);

		ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, entity, Map.class);
		
//		System.out.println(response.getBody());
		// choices = [{index=0, message={role=assistant, content={		
		Map<String, Object> body = response.getBody();
		List< Map<String, Object> > choices =  (List<Map<String, Object>>) body.get("choices");
		
		Map<String, Object> firstChoice = (Map<String,Object>) choices.get(0);
		
		Map<String, Object> aiMessage = (Map<String,Object>) firstChoice.get("message");
		
		String aiChatMessage = aiMessage.get("content").toString();
				
		return aiChatMessage;
	}
}