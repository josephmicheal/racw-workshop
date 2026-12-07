package com.racw.demo.service;

import com.racw.demo.dto.DepartmentRequest;
import com.racw.demo.dto.DepartmentResponse;
import com.racw.demo.dto.DepartmentSummary;
import com.racw.demo.dto.StaffRequest;
import com.racw.demo.dto.StaffResponse;
import com.racw.demo.dto.StudentRequest;
import com.racw.demo.dto.StudentResponse;
import com.racw.demo.exception.ResourceNotFoundException;
import com.racw.demo.model.Department;
import com.racw.demo.model.Staff;
import com.racw.demo.model.Student;
import com.racw.demo.repository.DepartmentRepository;
import com.racw.demo.repository.StaffRepository;
import com.racw.demo.repository.StudentRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Shared service for querying and managing college departments, staff, and student records.
 */
@Service
@Transactional(readOnly = true)
public class CollegeService {

	private final DepartmentRepository departmentRepository;
	private final StaffRepository staffRepository;
	private final StudentRepository studentRepository;

	public CollegeService(
			DepartmentRepository departmentRepository,
			StaffRepository staffRepository,
			StudentRepository studentRepository) {
		this.departmentRepository = departmentRepository;
		this.staffRepository = staffRepository;
		this.studentRepository = studentRepository;
	}

	public List<StudentResponse> getStudents(String department) {
		var students = (department == null || department.isBlank())
				? studentRepository.findAllWithDepartment()
				: studentRepository.findByDepartmentWithDepartment(department.trim());
		return students.stream().map(StudentResponse::from).toList();
	}

	public Optional<StudentResponse> getStudentById(Long id) {
		return studentRepository.findByIdWithDepartment(id).map(StudentResponse::from);
	}

	@Transactional
	public StudentResponse createStudent(StudentRequest request) {
		Student student = applyStudentFields(null, request);
		return StudentResponse.from(studentRepository.save(student));
	}

	@Transactional
	public StudentResponse updateStudent(Long id, StudentRequest request) {
		Student existing = studentRepository.findByIdWithDepartment(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
		applyStudentFields(existing, request);
		return StudentResponse.from(studentRepository.save(existing));
	}

	public List<StaffResponse> getStaff(String department) {
		var staffList = (department == null || department.isBlank())
				? staffRepository.findAllWithDepartment()
				: staffRepository.findByDepartmentWithDepartment(department.trim());
		return staffList.stream().map(StaffResponse::from).toList();
	}

	public Optional<StaffResponse> getStaffById(Long id) {
		return staffRepository.findByIdWithDepartment(id).map(StaffResponse::from);
	}

	@Transactional
	public StaffResponse createStaff(StaffRequest request) {
		Staff staff = applyStaffFields(null, request);
		return StaffResponse.from(staffRepository.save(staff));
	}

	@Transactional
	public StaffResponse updateStaff(Long id, StaffRequest request) {
		Staff existing = staffRepository.findByIdWithDepartment(id)
				.orElseThrow(() -> new ResourceNotFoundException("Staff not found with id: " + id));
		applyStaffFields(existing, request);
		return StaffResponse.from(staffRepository.save(existing));
	}

	public List<Department> getAllDepartments() {
		return departmentRepository.findAll(Sort.by("departmentId"));
	}

	public List<DepartmentResponse> getDepartmentResponses() {
		return getAllDepartments().stream().map(DepartmentResponse::from).toList();
	}

	public Optional<DepartmentResponse> getDepartmentById(Long id) {
		return departmentRepository.findById(id).map(DepartmentResponse::from);
	}

	@Transactional
	public DepartmentResponse createDepartment(DepartmentRequest request) {
		Department department = applyDepartmentFields(null, request);
		return DepartmentResponse.from(departmentRepository.save(department));
	}

	@Transactional
	public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {
		Department existing = departmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
		applyDepartmentFields(existing, request);
		return DepartmentResponse.from(departmentRepository.save(existing));
	}

	public List<DepartmentSummary> getDepartmentSummaries() {
		Map<Long, Long> staffCounts = toCountMap(staffRepository.countGroupedByDepartment());
		Map<Long, Long> studentCounts = toCountMap(studentRepository.countGroupedByDepartment());

		return getAllDepartments().stream()
				.map(dept -> new DepartmentSummary(
						dept.getDepartmentId(),
						dept.getDepartmentCode(),
						dept.getDepartmentName(),
						staffCounts.getOrDefault(dept.getDepartmentId(), 0L),
						studentCounts.getOrDefault(dept.getDepartmentId(), 0L)))
				.toList();
	}

	public long getTotalStaffCount() {
		return staffRepository.count();
	}

	public long getTotalStudentCount() {
		return studentRepository.count();
	}

	private Department applyDepartmentFields(Department target, DepartmentRequest request) {
		if (request == null) {
			throw new IllegalArgumentException("Department payload is required.");
		}
		String code = requireText(request.departmentCode(), "Department code").toUpperCase(Locale.ROOT);
		String name = requireText(request.departmentName(), "Department name");

		Long currentId = target == null ? null : target.getDepartmentId();
		ensureUnique(
				departmentRepository.findByDepartmentCodeIgnoreCase(code),
				Department::getDepartmentId,
				currentId,
				"Department code '" + code + "' already exists.");
		ensureUnique(
				departmentRepository.findByDepartmentNameIgnoreCase(name),
				Department::getDepartmentId,
				currentId,
				"Department name '" + name + "' already exists.");

		if (target == null) {
			return new Department(code, name);
		}
		target.setDepartmentCode(code);
		target.setDepartmentName(name);
		return target;
	}

	private Staff applyStaffFields(Staff target, StaffRequest request) {
		if (request == null) {
			throw new IllegalArgumentException("Staff payload is required.");
		}
		String staffCode = requireText(request.staffCode(), "Staff code").toUpperCase(Locale.ROOT);
		String firstName = requireText(request.firstName(), "First name");
		String lastName = requireText(request.lastName(), "Last name");
		String designation = requireText(request.designation(), "Designation");
		String email = requireText(request.email(), "Email").toLowerCase(Locale.ROOT);
		Department department = requireDepartment(request.departmentId());

		Long currentId = target == null ? null : target.getStaffId();
		ensureUnique(
				staffRepository.findByStaffCodeIgnoreCase(staffCode),
				Staff::getStaffId,
				currentId,
				"Staff code '" + staffCode + "' already exists.");
		ensureUnique(
				staffRepository.findByEmailIgnoreCase(email),
				Staff::getStaffId,
				currentId,
				"Staff email '" + email + "' already exists.");

		if (target == null) {
			return new Staff(staffCode, firstName, lastName, designation, email, department);
		}
		target.setStaffCode(staffCode);
		target.setFirstName(firstName);
		target.setLastName(lastName);
		target.setDesignation(designation);
		target.setEmail(email);
		target.setDepartment(department);
		return target;
	}

	private Student applyStudentFields(Student target, StudentRequest request) {
		if (request == null) {
			throw new IllegalArgumentException("Student payload is required.");
		}
		String rollNumber = requireText(request.rollNumber(), "Roll number").toUpperCase(Locale.ROOT);
		String firstName = requireText(request.firstName(), "First name");
		String lastName = requireText(request.lastName(), "Last name");
		String email = requireText(request.email(), "Email").toLowerCase(Locale.ROOT);
		Integer enrollmentYear = request.enrollmentYear();
		if (enrollmentYear == null || enrollmentYear < 1950 || enrollmentYear > 2100) {
			throw new IllegalArgumentException("Enrollment year must be between 1950 and 2100.");
		}
		Department department = requireDepartment(request.departmentId());

		Long currentId = target == null ? null : target.getStudentId();
		ensureUnique(
				studentRepository.findByRollNumberIgnoreCase(rollNumber),
				Student::getStudentId,
				currentId,
				"Roll number '" + rollNumber + "' already exists.");
		ensureUnique(
				studentRepository.findByEmailIgnoreCase(email),
				Student::getStudentId,
				currentId,
				"Student email '" + email + "' already exists.");

		if (target == null) {
			return new Student(rollNumber, firstName, lastName, email, enrollmentYear, department);
		}
		target.setRollNumber(rollNumber);
		target.setFirstName(firstName);
		target.setLastName(lastName);
		target.setEmail(email);
		target.setEnrollmentYear(enrollmentYear);
		target.setDepartment(department);
		return target;
	}

	private Department requireDepartment(Long departmentId) {
		if (departmentId == null) {
			throw new IllegalArgumentException("Department is required.");
		}
		return departmentRepository.findById(departmentId)
				.orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));
	}

	private static String requireText(String value, String fieldName) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " is required.");
		}
		return value.trim();
	}

	private static <T> void ensureUnique(
			Optional<T> existing,
			Function<T, Long> idExtractor,
			Long currentId,
			String errorMessage) {
		existing.ifPresent(found -> {
			if (!Objects.equals(idExtractor.apply(found), currentId)) {
				throw new IllegalArgumentException(errorMessage);
			}
		});
	}

	private static Map<Long, Long> toCountMap(List<Object[]> rows) {
		Map<Long, Long> counts = new HashMap<>();
		for (Object[] row : rows) {
			counts.put((Long) row[0], (Long) row[1]);
		}
		return counts;
	}
}
