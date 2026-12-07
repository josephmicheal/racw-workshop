package com.racw.demo.controller;

import com.racw.demo.dto.DepartmentRequest;
import com.racw.demo.dto.DepartmentResponse;
import com.racw.demo.service.CollegeService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

	private final CollegeService collegeService;

	public DepartmentController(CollegeService collegeService) {
		this.collegeService = collegeService;
	}

	@GetMapping
	public List<DepartmentResponse> getDepartments() {
		return collegeService.getDepartmentResponses();
	}

	@GetMapping("/{id}")
	public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long id) {
		return collegeService.getDepartmentById(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<DepartmentResponse> createDepartment(@RequestBody DepartmentRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(collegeService.createDepartment(request));
	}

	@PutMapping("/{id}")
	public ResponseEntity<DepartmentResponse> updateDepartment(
			@PathVariable Long id,
			@RequestBody DepartmentRequest request) {
		return ResponseEntity.ok(collegeService.updateDepartment(id, request));
	}
}
