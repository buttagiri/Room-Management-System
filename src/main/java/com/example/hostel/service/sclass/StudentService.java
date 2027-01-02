package com.example.hostel.service.sclass;

import com.example.hostel.service.sinterface.StudentServiceI;
import com.example.hostel.entity.Room;
import com.example.hostel.entity.Student;
import com.example.hostel.dto.StudentRequestDTO;
import com.example.hostel.dto.StudentResponseDTO;
import com.example.hostel.repository.RoomRepository;
import com.example.hostel.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService implements StudentServiceI {

    private final StudentRepository studentRepository;
    private final RoomRepository roomRepository;

    public StudentService(StudentRepository studentRepository, RoomRepository roomRepository) {
        this.studentRepository = studentRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO) {
        Student student = new Student();

        student.setName(studentRequestDTO.getName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setNumber(studentRequestDTO.getNumber());
        student.setAddress(studentRequestDTO.getAddress());

        if (studentRequestDTO.getRoomId() != null) {
            Room room = roomRepository.findById(studentRequestDTO.getRoomId())
                    .orElseThrow(() -> new RuntimeException("Room not found with id: " + studentRequestDTO.getRoomId()));
            student.setRoom(room);
        }

        Student savedStudent = studentRepository.save(student);
        Long roomId = (savedStudent.getRoom() != null) ? savedStudent.getRoom().getId() : null;

        return new StudentResponseDTO(savedStudent.getId(), savedStudent.getName(), roomId);
    }

    @Override
    public Page<Student> getAllStudents(String name, Pageable pageable) {
        if (name != null && !name.trim().isEmpty()) {
            return studentRepository.findByNameStartingWithIgnoreCase(name, pageable);
        }
        return studentRepository.findAll(pageable);
    }

    @Transactional
    @Override
    public StudentResponseDTO getStudentById(Long id) {
        Optional<Student> student = studentRepository.findById(id);

        if (student.isEmpty()) {
            return null;
        }

        Student studentDetails = student.get();
        Long roomId = (studentDetails.getRoom() != null) ? studentDetails.getRoom().getId() : null;

        return new StudentResponseDTO(studentDetails.getId(), studentDetails.getName(), roomId);
    }

    @Override
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setNumber(updatedStudent.getNumber());
        existingStudent.setAddress(updatedStudent.getAddress());

        if (updatedStudent.getRoom() != null && updatedStudent.getRoom().getId() != null) {
            Room room = roomRepository.findById(updatedStudent.getRoom().getId())
                    .orElseThrow(() -> new RuntimeException("Room not found with id: " + updatedStudent.getRoom().getId()));
            existingStudent.setRoom(room);
        }

        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public List<Student> getStudentsByRoomId(Long roomId) {
        return studentRepository.findByRoomId(roomId);
    }

    @Override
    public Long countStudentsByRoomId(Long roomId) {
        return studentRepository.countStudentsByRoomId(roomId);
    }

    @Override
    public Long countTotalStudents() {
        return studentRepository.countTotalStudents();
    }
}
