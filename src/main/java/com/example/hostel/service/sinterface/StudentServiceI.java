package com.example.hostel.service.sinterface;

import com.example.hostel.entity.Student;
import com.example.hostel.dto.StudentRequestDTO;
import com.example.hostel.dto.StudentResponseDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentServiceI {

    StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO);
    Page<Student> getAllStudents(String name, Pageable pageable);
    StudentResponseDTO getStudentById(Long id);
    Student updateStudent(Long id, Student updatedStudent);
    void deleteStudent(Long id);
    List<Student> getStudentsByRoomId(Long roomId);
    Long countStudentsByRoomId(Long roomId);
    Long countTotalStudents();
}
