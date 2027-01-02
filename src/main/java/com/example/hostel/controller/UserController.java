package com.example.hostel.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hostel.entity.UserEntity;
import com.example.hostel.service.sinterface.UserServiceI;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    private final UserServiceI userServiceI;

    public UserController(UserServiceI userServiceI){
        this.userServiceI = userServiceI;
    }

    @PostMapping
    public UserEntity createUser(@RequestBody UserEntity user){
        return userServiceI.createUser(user);
    }

    @GetMapping
    public List<UserEntity> getUsers(){
        return userServiceI.getUsers();
    }
}
