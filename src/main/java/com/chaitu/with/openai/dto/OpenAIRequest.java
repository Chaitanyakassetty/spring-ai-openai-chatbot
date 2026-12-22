package com.chaitu.with.openai.dto;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class OpenAIRequest {
	
	private String model;
	private List<Message> messages;
	private Map<String, String> response_format;


	@Data
	public static class Message{
		private String role;
		private String content;
	}
}