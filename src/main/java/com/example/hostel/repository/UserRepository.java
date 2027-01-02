package com.example.hostel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hostel.entity.UserEntity;

public interface UserRepository  extends JpaRepository<UserEntity,Long>{
    UserEntity findByUsername(String username);
}
