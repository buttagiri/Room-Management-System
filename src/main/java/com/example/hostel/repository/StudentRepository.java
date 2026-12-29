package com.example.hostel.repository;

import com.example.hostel.entity.Student;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student , Long>{
        
}
