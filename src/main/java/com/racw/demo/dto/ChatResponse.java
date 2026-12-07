package com.racw.demo.dto;

public record ChatResponse(
		String reply,
		String model,
		boolean llmConnected) {
}
