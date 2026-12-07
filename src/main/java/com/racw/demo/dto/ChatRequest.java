package com.racw.demo.dto;

import java.util.List;

public record ChatRequest(
		String message,
		String model,
		List<ChatMessage> history) {
}
