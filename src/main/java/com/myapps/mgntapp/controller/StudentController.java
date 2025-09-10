package com.myapps.mgntapp.controller;

import com.myapps.mgntapp.model.Department;
import com.myapps.mgntapp.model.Student;
import com.myapps.mgntapp.repository.DepartmentRepository;
import com.myapps.mgntapp.repository.StudentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@Slf4j
@Tag(name = "Student API", description = "CRUD operations and healthcheck for Student management")
public class StudentController {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @GetMapping
    @Operation(summary = "Get all students", description = "Returns a list of all students.")
    public List<Student> getAllStudents() {
        log.info("Fetching all students");
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID", description = "Returns a student by their ID.")
    public ResponseEntity<Student> getStudentById(
            @Parameter(description = "Student ID", required = true, example = "1") @PathVariable Long id) {
        log.info("Fetching student with id: {}", id);
        Optional<Student> student = studentRepository.findById(id);
        return student.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    @Operation(summary = "Create or update student", description = "Creates a new student or updates an existing one by roll number. All validations and relationships are handled.")
    public ResponseEntity<?> createStudent(
            @Parameter(description = "Student object with all required fields and relationships", required = true) @Valid @RequestBody Student student) {
        log.info("Creating or updating student: {}", student);
        // Ensure mobile starts with +91
        if (student.getMobile() != null && !student.getMobile().startsWith("+91")) {
            student.setMobile("+91" + student.getMobile().replaceAll("^\\+?91", ""));
        }
        // Handle Department
        if (student.getDepartment() != null && student.getDepartment().getDeptName() != null) {
            Department existingDept = departmentRepository.findByDeptName(student.getDepartment().getDeptName());
            if (existingDept != null) {
                student.setDepartment(existingDept);
            }
        }
        Student existingStudent = studentRepository.findByRollNo(student.getRollNo());
        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setAddress(student.getAddress());
            existingStudent.setMobile(student.getMobile());
            existingStudent.setDepartment(student.getDepartment());
            Student updatedStudent = studentRepository.save(existingStudent);
            log.info("Updated student with rollNo {}", student.getRollNo());
            return ResponseEntity.ok(updatedStudent);
        } else {
            Student savedStudent = studentRepository.save(student);
            log.info("Created new student with rollNo {}", student.getRollNo());
            return ResponseEntity.ok(savedStudent);
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update student by ID", description = "Updates an existing student by their ID. All validations and relationships are handled.")
    public ResponseEntity<?> updateStudent(
            @Parameter(description = "Student ID", required = true, example = "1") @PathVariable Long id,
            @Parameter(description = "Student object with all required fields and relationships", required = true) @RequestBody Student studentDetails) {
        log.info("Updating student with id: {}", id);
        Optional<Student> studentOptional = studentRepository.findById(id);
        if (studentOptional.isEmpty()) {
            log.warn("Student with id {} not found", id);
            return ResponseEntity.notFound().build();
        }
        // Ensure mobile starts with +91
        if (studentDetails.getMobile() != null && !studentDetails.getMobile().startsWith("+91")) {
            studentDetails.setMobile("+91" + studentDetails.getMobile().replaceAll("^\\+?91", ""));
        }
        // Handle Department
        if (studentDetails.getDepartment() != null && studentDetails.getDepartment().getDeptName() != null) {
            Department existingDept = departmentRepository.findByDeptName(studentDetails.getDepartment().getDeptName());
            if (existingDept != null) {
                studentDetails.setDepartment(existingDept);
            }
        }
        Student student = studentOptional.get();
        student.setRollNo(studentDetails.getRollNo());
        student.setName(studentDetails.getName());
        student.setAddress(studentDetails.getAddress());
        student.setMobile(studentDetails.getMobile());
        student.setDepartment(studentDetails.getDepartment());
        Student updatedStudent = studentRepository.save(student);
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete student by ID", description = "Deletes a student by their ID.")
    public ResponseEntity<?> deleteStudent(
            @Parameter(description = "Student ID", required = true, example = "1") @PathVariable Long id) {
        log.info("Deleting student with id: {}", id);
        if (!studentRepository.existsById(id)) {
            log.warn("Student with id {} not found for deletion", id);
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/healthcheck")
    @Operation(summary = "Healthcheck endpoint", description = "Returns service health status.")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Service is healthy and running!");
    }
}
