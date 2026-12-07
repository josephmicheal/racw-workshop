package com.racw.demo.dto;

import java.util.List;

public record LlmStatusResponse(
		boolean available,
		String configuredModel,
		List<String> availableModels,
		String endpoint) {
}
