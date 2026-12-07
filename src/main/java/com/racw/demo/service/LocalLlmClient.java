package com.racw.demo.service;

import com.racw.demo.dto.ChatMessage;
import com.racw.demo.dto.LlmStatusResponse;
import java.util.List;

/**
 * Abstraction for talking to a locally running LLM server (such as Ollama).
 */
public interface LocalLlmClient {

	String chat(String systemPrompt, List<ChatMessage> history, String userMessage, String modelOverride);

	LlmStatusResponse getStatus();
}
