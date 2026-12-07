package com.racw.demo.controller;

import com.racw.demo.service.CollegeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Web UI controller serving the college dashboard, student directory, and admin pages.
 */
@Controller
public class CollegeWebController {

	private final CollegeService collegeService;

	public CollegeWebController(CollegeService collegeService) {
		this.collegeService = collegeService;
	}

	@GetMapping({ "/", "/dashboard" })
	public String dashboard(Model model) {
		var departmentSummaries = collegeService.getDepartmentSummaries();
		model.addAttribute("activePage", "dashboard");
		model.addAttribute("departmentCount", departmentSummaries.size());
		model.addAttribute("staffCount", collegeService.getTotalStaffCount());
		model.addAttribute("studentCount", collegeService.getTotalStudentCount());
		model.addAttribute("departments", departmentSummaries);
		return "dashboard";
	}

	@GetMapping("/student-details")
	public String studentDetails(@RequestParam(required = false) String department, Model model) {
		String selectedDepartment = (department == null || department.isBlank()) ? "" : department.trim();
		model.addAttribute("activePage", "students");
		model.addAttribute("selectedDepartment", selectedDepartment);
		model.addAttribute("departments", collegeService.getAllDepartments());
		model.addAttribute("students", collegeService.getStudents(selectedDepartment));
		return "students";
	}

	@GetMapping("/admin")
	public String admin(Model model) {
		model.addAttribute("activePage", "admin");
		model.addAttribute("departments", collegeService.getDepartmentResponses());
		model.addAttribute("staffList", collegeService.getStaff(null));
		model.addAttribute("students", collegeService.getStudents(null));
		return "admin";
	}

	@GetMapping("/principal-chat")
	public String principalChat(Model model) {
		model.addAttribute("activePage", "chat");
		return "principal-chat";
	}
}
