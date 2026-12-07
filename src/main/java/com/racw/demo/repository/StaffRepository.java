package com.racw.demo.repository;

import com.racw.demo.model.Staff;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StaffRepository extends JpaRepository<Staff, Long> {

	@Query("SELECT s FROM Staff s JOIN FETCH s.department ORDER BY s.staffId")
	List<Staff> findAllWithDepartment();

	@Query("SELECT s FROM Staff s JOIN FETCH s.department WHERE LOWER(s.department.departmentCode) = LOWER(:department) OR LOWER(s.department.departmentName) = LOWER(:department) ORDER BY s.staffId")
	List<Staff> findByDepartmentWithDepartment(@Param("department") String department);

	@Query("SELECT s FROM Staff s JOIN FETCH s.department WHERE s.staffId = :id")
	Optional<Staff> findByIdWithDepartment(@Param("id") Long id);

	@Query("SELECT s.department.departmentId, COUNT(s) FROM Staff s GROUP BY s.department.departmentId")
	List<Object[]> countGroupedByDepartment();

	Optional<Staff> findByStaffCodeIgnoreCase(String staffCode);

	Optional<Staff> findByEmailIgnoreCase(String email);
}
