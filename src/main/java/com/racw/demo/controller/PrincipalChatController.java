package com.racw.demo.controller;

import com.racw.demo.dto.ChatRequest;
import com.racw.demo.dto.ChatResponse;
import com.racw.demo.dto.LlmStatusResponse;
import com.racw.demo.service.PrincipalChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class PrincipalChatController {

	private final PrincipalChatService principalChatService;

	public PrincipalChatController(PrincipalChatService principalChatService) {
		this.principalChatService = principalChatService;
	}

	@GetMapping("/status")
	public LlmStatusResponse getStatus() {
		return principalChatService.getStatus();
	}

	@PostMapping
	public ChatResponse chat(@RequestBody ChatRequest request) {
		return principalChatService.ask(request);
	}
}
