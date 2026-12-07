package com.racw.demo.dto;

import com.racw.demo.model.Department;

public record DepartmentResponse(
		Long departmentId,
		String departmentCode,
		String departmentName) {

	public static DepartmentResponse from(Department department) {
		return new DepartmentResponse(
				department.getDepartmentId(),
				department.getDepartmentCode(),
				department.getDepartmentName());
	}
}
