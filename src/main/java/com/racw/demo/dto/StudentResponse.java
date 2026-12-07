package com.racw.demo.dto;

import com.racw.demo.model.Student;

public record StudentResponse(
		Long studentId,
		String rollNumber,
		String firstName,
		String lastName,
		String email,
		Integer enrollmentYear,
		Long departmentId,
		String departmentCode,
		String departmentName) {

	public static StudentResponse from(Student student) {
		return new StudentResponse(
				student.getStudentId(),
				student.getRollNumber(),
				student.getFirstName(),
				student.getLastName(),
				student.getEmail(),
				student.getEnrollmentYear(),
				student.getDepartment().getDepartmentId(),
				student.getDepartment().getDepartmentCode(),
				student.getDepartment().getDepartmentName());
	}
}
