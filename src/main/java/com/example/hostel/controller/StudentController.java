package com.example.hostel.controller;

import com.example.hostel.entity.Student;
import com.example.hostel.service.sinterface.StudentServiceI;
import com.example.hostel.dto.StudentRequestDTO;
import com.example.hostel.dto.StudentResponseDTO;
import com.example.hostel.apiresponse.ApiResponse;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentServiceI studentServiceI;

    public StudentController(StudentServiceI studentServiceI) {
        this.studentServiceI = studentServiceI;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponseDTO>> createStudent(@Valid @RequestBody StudentRequestDTO studentRequestDTO) {
        StudentResponseDTO response = studentServiceI.createStudent(studentRequestDTO);
        ApiResponse<StudentResponseDTO> apiResponse = new ApiResponse<>(true, "Student Created Successfully", response);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping
    public ResponseEntity<Page<Student>> getAllStudents(
        @RequestParam(required = false) String name,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Student> students = studentServiceI.getAllStudents(name, pageable);

        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getStudentById(@PathVariable Long id) {
        StudentResponseDTO response = studentServiceI.getStudentById(id);

        if (response != null) {
            ApiResponse<StudentResponseDTO> apiResponse = new ApiResponse<>(true, "Student Fetched Successfully", response);
            return ResponseEntity.ok(apiResponse);
        } else {
            ApiResponse<StudentResponseDTO> apiResponse = new ApiResponse<>(false, "Student not found", response);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);
        }
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        return studentServiceI.updateStudent(id, updatedStudent);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentServiceI.deleteStudent(id);
        return "Student deleted successfully!";
    }

    @GetMapping("/giri")
    public String getMethodName(@RequestParam String param) {
        return "I'm Back";
    }

    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> countTotalStudents() {
        Long count = studentServiceI.countTotalStudents();
        ApiResponse<Long> apiResponse = new ApiResponse<>(true, "Total student count fetched successfully", count);
        return ResponseEntity.ok(apiResponse);
    }
}
