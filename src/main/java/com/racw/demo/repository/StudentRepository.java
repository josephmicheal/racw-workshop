package com.racw.demo.repository;

import com.racw.demo.model.Student;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

	@Query("SELECT s FROM Student s JOIN FETCH s.department ORDER BY s.studentId")
	List<Student> findAllWithDepartment();

	@Query("SELECT s FROM Student s JOIN FETCH s.department WHERE LOWER(s.department.departmentCode) = LOWER(:department) OR LOWER(s.department.departmentName) = LOWER(:department) ORDER BY s.studentId")
	List<Student> findByDepartmentWithDepartment(@Param("department") String department);

	@Query("SELECT s FROM Student s JOIN FETCH s.department WHERE s.studentId = :id")
	Optional<Student> findByIdWithDepartment(@Param("id") Long id);

	@Query("SELECT s.department.departmentId, COUNT(s) FROM Student s GROUP BY s.department.departmentId")
	List<Object[]> countGroupedByDepartment();

	Optional<Student> findByRollNumberIgnoreCase(String rollNumber);

	Optional<Student> findByEmailIgnoreCase(String email);
}
