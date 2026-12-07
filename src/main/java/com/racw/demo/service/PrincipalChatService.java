package com.racw.demo.service;

import com.racw.demo.dto.ChatMessage;
import com.racw.demo.dto.ChatRequest;
import com.racw.demo.dto.ChatResponse;
import com.racw.demo.dto.DepartmentSummary;
import com.racw.demo.dto.LlmStatusResponse;
import com.racw.demo.dto.StaffResponse;
import com.racw.demo.dto.StudentResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Answers the Principal's natural-language questions by grounding a local LLM
 * in live H2 database records from {@link CollegeService}.
 */
@Service
public class PrincipalChatService {

	private final CollegeService collegeService;
	private final LocalLlmClient llmClient;
	private final String defaultModel;

	public PrincipalChatService(
			CollegeService collegeService,
			LocalLlmClient llmClient,
			@Value("${college.llm.model:llama3.2:1b}") String defaultModel) {
		this.collegeService = collegeService;
		this.llmClient = llmClient;
		this.defaultModel = defaultModel;
	}

	public LlmStatusResponse getStatus() {
		return llmClient.getStatus();
	}

	public ChatResponse ask(ChatRequest request) {
		if (request == null || request.message() == null || request.message().isBlank()) {
			throw new IllegalArgumentException("Please enter a question.");
		}
		String activeModel = (request.model() == null || request.model().isBlank())
				? defaultModel
				: request.model().trim();

		String systemPrompt = buildSystemPrompt();
		List<ChatMessage> recentHistory = trimHistory(request.history());

		try {
			String reply = llmClient.chat(systemPrompt, recentHistory, request.message().trim(), activeModel);
			return new ChatResponse(reply, activeModel, true);
		} catch (Exception ex) {
			return new ChatResponse(
					"Unable to reach the local LLM at Ollama (" + ex.getMessage()
							+ "). Please ensure Ollama is running locally (e.g. `ollama serve`) and model `"
							+ activeModel + "` is available.",
					activeModel,
					false);
		}
	}

	private List<ChatMessage> trimHistory(List<ChatMessage> history) {
		if (history == null || history.isEmpty()) {
			return List.of();
		}
		int maxMessages = 10;
		int start = Math.max(0, history.size() - maxMessages);
		return history.subList(start, history.size());
	}

	String buildSystemPrompt() {
		List<DepartmentSummary> departments = collegeService.getDepartmentSummaries();
		List<StaffResponse> staffList = collegeService.getStaff(null);
		List<StudentResponse> students = collegeService.getStudents(null);

		StringBuilder sb = new StringBuilder();
		sb.append("You are the official AI assistant for the Principal of ")
				.append("Rani Anna Government College for Women, Tirunelveli.\n")
				.append("Answer concisely, accurately, and politely using ONLY the live college database records below. ")
				.append("Never invent student names, staff names, roll numbers, emails, or counts. ")
				.append("If something is not in the records, state that clearly.\n\n");

		sb.append("=== COLLEGE PROFILE ===\n")
				.append("Name: Rani Anna Government College for Women\n")
				.append("Location: Gandhi Nagar, Tirunelveli - 627 008, Tamil Nadu\n")
				.append("Phone: 0462 - 2322432, 2321657 | Email: raniannacollege@gmail.com\n")
				.append("Totals: ").append(departments.size()).append(" departments, ")
				.append(staffList.size()).append(" staff, ")
				.append(students.size()).append(" students.\n\n");

		sb.append("=== DEPARTMENTS ===\n");
		for (DepartmentSummary d : departments) {
			sb.append("- ").append(d.departmentName())
					.append(" (Code: ").append(d.departmentCode())
					.append(", ID: ").append(d.departmentId())
					.append(", Staff: ").append(d.staffCount())
					.append(", Students: ").append(d.studentCount()).append(")\n");
		}

		sb.append("\n=== STAFF DIRECTORY ===\n");
		for (StaffResponse st : staffList) {
			sb.append("- ").append(st.staffCode()).append(" | ")
					.append(st.firstName()).append(" ").append(st.lastName())
					.append(" | ").append(st.designation())
					.append(" | Dept: ").append(st.departmentName()).append(" (").append(st.departmentCode()).append(")")
					.append(" | Email: ").append(st.email()).append("\n");
		}

		sb.append("\n=== STUDENT DIRECTORY ===\n");
		for (StudentResponse s : students) {
			sb.append("- ").append(s.rollNumber()).append(" | ")
					.append(s.firstName()).append(" ").append(s.lastName())
					.append(" | Dept: ").append(s.departmentName()).append(" (").append(s.departmentCode()).append(")")
					.append(" | Batch: ").append(s.enrollmentYear())
					.append(" | Email: ").append(s.email()).append("\n");
		}

		return sb.toString();
	}
}
