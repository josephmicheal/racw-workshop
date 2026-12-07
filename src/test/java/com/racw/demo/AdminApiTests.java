package com.racw.demo;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
@Transactional
class AdminApiTests {

	@Autowired
	private WebApplicationContext webApplicationContext;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	}

	@Test
	void createAndUpdateDepartment() throws Exception {
		mockMvc.perform(get("/departments"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(3)));

		mockMvc.perform(post("/departments")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"departmentCode\":\"PHY\",\"departmentName\":\"Physics\"}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.departmentCode", is("PHY")))
				.andExpect(jsonPath("$.departmentName", is("Physics")));

		mockMvc.perform(put("/departments/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"departmentCode\":\"CS\",\"departmentName\":\"Computer Science & AI\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.departmentName", is("Computer Science & AI")));

		mockMvc.perform(post("/departments")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"departmentCode\":\"CS\",\"departmentName\":\"Duplicate\"}"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void createAndUpdateStaff() throws Exception {
		mockMvc.perform(get("/staff"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(15)));

		mockMvc.perform(post("/staff")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "staffCode": "STFCS06",
								  "firstName": "Valliammai",
								  "lastName": "Sundaram",
								  "designation": "Assistant Professor",
								  "email": "valliammai.s@college.edu",
								  "departmentId": 1
								}
								"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.staffCode", is("STFCS06")))
				.andExpect(jsonPath("$.firstName", is("Valliammai")));

		mockMvc.perform(put("/staff/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "staffCode": "STFCS01",
								  "firstName": "Subramanian",
								  "lastName": "Natarajan",
								  "designation": "Head of Department",
								  "email": "subramanian.n@college.edu",
								  "departmentId": 1
								}
								"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.designation", is("Head of Department")));
	}

	@Test
	void createAndUpdateStudent() throws Exception {
		mockMvc.perform(post("/students")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "rollNumber": "CS2026011",
								  "firstName": "Tamilselvi",
								  "lastName": "Murugan",
								  "email": "tamilselvi.m@student.college.edu",
								  "enrollmentYear": 2026,
								  "departmentId": 1
								}
								"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.rollNumber", is("CS2026011")))
				.andExpect(jsonPath("$.departmentCode", is("CS")));

		mockMvc.perform(put("/students/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "rollNumber": "CS2026001",
								  "firstName": "Aravindhan",
								  "lastName": "Baskaran",
								  "email": "aravindhan.updated@student.college.edu",
								  "enrollmentYear": 2026,
								  "departmentId": 2
								}
								"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.email", is("aravindhan.updated@student.college.edu")))
				.andExpect(jsonPath("$.departmentCode", is("MATH")));

		mockMvc.perform(put("/students/999")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "rollNumber": "CS2026999",
								  "firstName": "Test",
								  "lastName": "User",
								  "email": "test@student.college.edu",
								  "enrollmentYear": 2026,
								  "departmentId": 1
								}
								"""))
				.andExpect(status().isNotFound());
	}
}
