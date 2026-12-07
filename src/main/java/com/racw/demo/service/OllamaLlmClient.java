package com.racw.demo.service;

import com.racw.demo.dto.ChatMessage;
import com.racw.demo.dto.LlmStatusResponse;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

/**
 * Ollama REST API client using {@link RestClient} to chat with a local LLM.
 */
@Service
public class OllamaLlmClient implements LocalLlmClient {

	private final RestClient restClient;
	private final String baseUrl;
	private final String defaultModel;

	public OllamaLlmClient(
			@Value("${college.llm.base-url:http://localhost:11434}") String baseUrl,
			@Value("${college.llm.model:llama3.2:1b}") String defaultModel) {
		this.baseUrl = baseUrl;
		this.defaultModel = defaultModel;
		this.restClient = RestClient.builder().baseUrl(baseUrl).build();
	}

	@Override
	public String chat(String systemPrompt, List<ChatMessage> history, String userMessage, String modelOverride) {
		String model = (modelOverride == null || modelOverride.isBlank()) ? defaultModel : modelOverride.trim();

		List<OllamaMessage> messages = new ArrayList<>();
		messages.add(new OllamaMessage("system", systemPrompt));
		if (history != null) {
			for (ChatMessage msg : history) {
				if (msg != null && msg.content() != null && !msg.content().isBlank()) {
					String role = "assistant".equalsIgnoreCase(msg.role()) ? "assistant" : "user";
					messages.add(new OllamaMessage(role, msg.content()));
				}
			}
		}
		messages.add(new OllamaMessage("user", userMessage));

		OllamaChatResponse response = restClient.post()
				.uri("/api/chat")
				.body(new OllamaChatRequest(model, messages, false))
				.retrieve()
				.body(OllamaChatResponse.class);

		if (response == null || response.message() == null || response.message().content() == null) {
			throw new IllegalStateException("Local LLM returned an empty response.");
		}
		return response.message().content().trim();
	}

	@Override
	public LlmStatusResponse getStatus() {
		try {
			OllamaTagsResponse tags = restClient.get()
					.uri("/api/tags")
					.retrieve()
					.body(OllamaTagsResponse.class);
			List<String> models = (tags == null || tags.models() == null)
					? List.of()
					: tags.models().stream().map(OllamaModel::name).toList();
			return new LlmStatusResponse(true, defaultModel, models, baseUrl);
		} catch (Exception ex) {
			return new LlmStatusResponse(false, defaultModel, List.of(), baseUrl);
		}
	}

	private record OllamaChatRequest(String model, List<OllamaMessage> messages, boolean stream) {
	}

	private record OllamaMessage(String role, String content) {
	}

	private record OllamaChatResponse(OllamaMessage message) {
	}

	private record OllamaTagsResponse(List<OllamaModel> models) {
	}

	private record OllamaModel(String name) {
	}
}
