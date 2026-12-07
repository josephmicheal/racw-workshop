package com.racw.demo.dto;

public record StudentRequest(
		String rollNumber,
		String firstName,
		String lastName,
		String email,
		Integer enrollmentYear,
		Long departmentId) {
}
