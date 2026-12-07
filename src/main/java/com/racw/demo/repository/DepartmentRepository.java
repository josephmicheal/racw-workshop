package com.racw.demo.repository;

import com.racw.demo.model.Department;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

	Optional<Department> findByDepartmentCodeIgnoreCase(String departmentCode);

	Optional<Department> findByDepartmentNameIgnoreCase(String departmentName);
}
