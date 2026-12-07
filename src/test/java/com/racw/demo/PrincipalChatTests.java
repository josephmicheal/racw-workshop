package com.racw.demo;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.racw.demo.dto.ChatMessage;
import com.racw.demo.dto.ChatRequest;
import com.racw.demo.dto.ChatResponse;
import com.racw.demo.dto.LlmStatusResponse;
import com.racw.demo.service.CollegeService;
import com.racw.demo.service.LocalLlmClient;
import com.racw.demo.service.PrincipalChatService;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class PrincipalChatTests {

	@Autowired
	private WebApplicationContext webApplicationContext;

	@Autowired
	private CollegeService collegeService;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	}

	@Test
	void chatServiceIncludesLiveDatabaseContextInPrompt() {
		AtomicReference<String> capturedPrompt = new AtomicReference<>();
		LocalLlmClient stubClient = new LocalLlmClient() {
			@Override
			public String chat(String systemPrompt, List<ChatMessage> history, String userMessage, String model) {
				capturedPrompt.set(systemPrompt);
				return "Computer Science has 10 students and 5 staff.";
			}

			@Override
			public LlmStatusResponse getStatus() {
				return new LlmStatusResponse(true, "llama3.2:1b", List.of("llama3.2:1b"), "http://localhost:11434");
			}
		};

		PrincipalChatService chatService = new PrincipalChatService(collegeService, stubClient, "llama3.2:1b");
		ChatResponse response = chatService.ask(new ChatRequest("How many students in CS?", null, List.of()));

		assertTrue(response.llmConnected());
		assertEquals("Computer Science has 10 students and 5 staff.", response.reply());
		assertTrue(capturedPrompt.get().contains("Rani Anna Government College for Women, Tirunelveli"));
		assertTrue(capturedPrompt.get().contains("CS2026001 | Aravindhan Baskaran"));
		assertTrue(capturedPrompt.get().contains("STFCS01 | Subramanian Natarajan"));
	}

	@Test
	void chatServiceHandlesOfflineLlmGracefully() {
		LocalLlmClient failingClient = new LocalLlmClient() {
			@Override
			public String chat(String systemPrompt, List<ChatMessage> history, String userMessage, String model) {
				throw new IllegalStateException("Connection refused");
			}

			@Override
			public LlmStatusResponse getStatus() {
				return new LlmStatusResponse(false, "llama3.2:1b", List.of(), "http://localhost:11434");
			}
		};

		PrincipalChatService chatService = new PrincipalChatService(collegeService, failingClient, "llama3.2:1b");
		ChatResponse response = chatService.ask(new ChatRequest("List departments", null, List.of()));

		assertFalse(response.llmConnected());
		assertTrue(response.reply().contains("Unable to reach the local LLM"));
	}

	@Test
	void chatEndpointValidatesBlankMessageAndExposesStatus() throws Exception {
		mockMvc.perform(post("/api/chat")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"message\":\"   \"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message", is("Please enter a question.")));

		mockMvc.perform(get("/api/chat/status"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.configuredModel", is("llama3.2:1b")));
	}
}
