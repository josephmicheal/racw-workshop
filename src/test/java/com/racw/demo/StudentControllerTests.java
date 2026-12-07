package com.racw.demo;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.racw.demo.repository.DepartmentRepository;
import com.racw.demo.repository.StaffRepository;
import com.racw.demo.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class StudentControllerTests {

	@Autowired
	private WebApplicationContext webApplicationContext;

	@Autowired
	private DepartmentRepository departmentRepository;

	@Autowired
	private StaffRepository staffRepository;

	@Autowired
	private StudentRepository studentRepository;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	}

	@Test
	void seedDataLoadsExpectedCounts() {
		assertEquals(3, departmentRepository.count());
		assertEquals(15, staffRepository.count());
		assertEquals(30, studentRepository.count());
	}

	@Test
	void getAllStudentsReturnsAllThirtyStudents() throws Exception {
		mockMvc.perform(get("/students"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(30)))
				.andExpect(jsonPath("$[0].firstName", is("Aravindhan")));
	}

	@Test
	void getStudentsByDepartmentFiltersCorrectly() throws Exception {
		mockMvc.perform(get("/students").param("department", "CS"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(10)));

		mockMvc.perform(get("/students").param("department", "Maths"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(10)));

		mockMvc.perform(get("/students").param("department", "Chemistry"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(10)));
	}

	@Test
	void getStudentByIdReturnsStudentOrNotFound() throws Exception {
		mockMvc.perform(get("/students/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.rollNumber", is("CS2026001")));

		mockMvc.perform(get("/students/999"))
				.andExpect(status().isNotFound());
	}
}
