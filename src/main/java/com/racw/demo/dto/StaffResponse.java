package com.racw.demo.dto;

import com.racw.demo.model.Staff;

public record StaffResponse(
		Long staffId,
		String staffCode,
		String firstName,
		String lastName,
		String designation,
		String email,
		Long departmentId,
		String departmentCode,
		String departmentName) {

	public static StaffResponse from(Staff staff) {
		return new StaffResponse(
				staff.getStaffId(),
				staff.getStaffCode(),
				staff.getFirstName(),
				staff.getLastName(),
				staff.getDesignation(),
				staff.getEmail(),
				staff.getDepartment().getDepartmentId(),
				staff.getDepartment().getDepartmentCode(),
				staff.getDepartment().getDepartmentName());
	}
}
