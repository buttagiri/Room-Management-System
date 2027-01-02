package com.example.hostel.service.sinterface;

import java.util.List;

import com.example.hostel.entity.UserEntity;

public interface UserServiceI {
    public UserEntity createUser(UserEntity user);
    public List<UserEntity> getUsers();
}
