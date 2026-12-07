package com.racw.demo.controller;

import com.racw.demo.dto.StudentRequest;
import com.racw.demo.dto.StudentResponse;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

	private final CollegeService collegeService;

	public StudentController(CollegeService collegeService) {
		this.collegeService = collegeService;
	}

	@GetMapping
	public List<StudentResponse> getStudents(@RequestParam(required = false) String department) {
		return collegeService.getStudents(department);
	}

	@GetMapping("/{id}")
	public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
		return collegeService.getStudentById(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<StudentResponse> createStudent(@RequestBody StudentRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(collegeService.createStudent(request));
	}

	@PutMapping("/{id}")
	public ResponseEntity<StudentResponse> updateStudent(
			@PathVariable Long id,
			@RequestBody StudentRequest request) {
		return ResponseEntity.ok(collegeService.updateStudent(id, request));
	}
}
