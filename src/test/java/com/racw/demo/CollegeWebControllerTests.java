package com.racw.demo;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class CollegeWebControllerTests {

	@Autowired
	private WebApplicationContext webApplicationContext;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	}

	@Test
	void dashboardRendersCollegeDetailsAndCommonMenu() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(view().name("dashboard"))
				.andExpect(content().string(containsString("Rani Anna Government College for Women")))
				.andExpect(content().string(containsString("Tirunelveli")))
				.andExpect(content().string(containsString("href=\"/\"")))
				.andExpect(content().string(containsString("href=\"/student-details\"")))
				.andExpect(content().string(containsString("href=\"/admin\"")));

		mockMvc.perform(get("/dashboard"))
				.andExpect(status().isOk())
				.andExpect(view().name("dashboard"));
	}

	@Test
	void studentDetailsPageRendersStudentTableAndCommonMenu() throws Exception {
		mockMvc.perform(get("/student-details"))
				.andExpect(status().isOk())
				.andExpect(view().name("students"))
				.andExpect(content().string(containsString("href=\"/\"")))
				.andExpect(content().string(containsString("href=\"/student-details\"")))
				.andExpect(content().string(containsString("href=\"/admin\"")))
				.andExpect(content().string(containsString("Aravindhan Baskaran")))
				.andExpect(content().string(containsString("Iniyan Kandasamy")))
				.andExpect(content().string(containsString("Kathiravan Veerappan")));
	}

	@Test
	void adminPageRendersAllManagementSectionsAndCommonMenu() throws Exception {
		mockMvc.perform(get("/admin"))
				.andExpect(status().isOk())
				.andExpect(view().name("admin"))
				.andExpect(content().string(containsString("href=\"/\"")))
				.andExpect(content().string(containsString("href=\"/student-details\"")))
				.andExpect(content().string(containsString("href=\"/admin\"")))
				.andExpect(content().string(containsString("Manage College Records")))
				.andExpect(content().string(containsString("Add Student")))
				.andExpect(content().string(containsString("Add Staff")))
				.andExpect(content().string(containsString("Add Department")));
	}

	@Test
	void collegeBackgroundImagesAreServed() throws Exception {
		for (String path : new String[] {
				"/images/logo.png",
				"/images/campus-hero.jpg",
				"/images/campus-bg-1.jpg",
				"/images/campus-bg-2.jpg",
				"/images/campus-slider-5.jpg",
				"/images/campus-slider-6.jpg"
		}) {
			mockMvc.perform(get(path)).andExpect(status().isOk());
		}
	}

	@Test
	void principalChatPageRendersAndNavbarIncludesLink() throws Exception {
		mockMvc.perform(get("/principal-chat"))
				.andExpect(status().isOk())
				.andExpect(view().name("principal-chat"))
				.andExpect(content().string(containsString("href=\"/principal-chat\"")))
				.andExpect(content().string(containsString("College Assistant Chat")));
	}

	@Test
	void studentDetailsPageFiltersByDepartment() throws Exception {
		mockMvc.perform(get("/student-details").param("department", "CS"))
				.andExpect(status().isOk())
				.andExpect(view().name("students"))
				.andExpect(content().string(containsString("Aravindhan Baskaran")))
				.andExpect(content().string(not(containsString("Iniyan Kandasamy"))));
	}
}
