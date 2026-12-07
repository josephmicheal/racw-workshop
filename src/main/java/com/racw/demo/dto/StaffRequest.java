package com.racw.demo.dto;

public record StaffRequest(
		String staffCode,
		String firstName,
		String lastName,
		String designation,
		String email,
		Long departmentId) {
}
