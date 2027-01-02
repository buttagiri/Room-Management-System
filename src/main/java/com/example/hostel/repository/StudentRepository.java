package com.example.hostel.repository;

import com.example.hostel.entity.Student;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student , Long>{

    List<Student> findByRoomId(Long roomId);
    Page<Student> findByNameStartingWithIgnoreCase(String name, Pageable pageable);

    @Query(value = "SELECT COUNT(*) FROM STUDENTS WHERE ROOM_ID = :roomId", nativeQuery = true)
    Long countStudentsByRoomId(@Param("roomId") Long roomId);

    @Query(value = "SELECT COUNT(*) FROM STUDENTS", nativeQuery = true)
    Long countTotalStudents();
}
