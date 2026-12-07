package com.racw.demo.dto;

public record DepartmentSummary(
		Long departmentId,
		String departmentCode,
		String departmentName,
		long staffCount,
		long studentCount) {
}
