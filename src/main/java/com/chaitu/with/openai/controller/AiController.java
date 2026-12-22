package com.chaitu.with.openai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.chaitu.with.openai.dto.ChatInpData;
import com.chaitu.with.openai.service.AiService;

	@RestController
	public class AiController {
		
		@Autowired
		private AiService aiService;
		
		@GetMapping("/")
		public String index() {
			return "Server is running";
		}
		
		@PostMapping("/ai/chat")
		public Object chat(@RequestBody ChatInpData chatInpData) {
			
			return aiService.chat(chatInpData.getMessage());
			//return chatInpData;
		}
	}