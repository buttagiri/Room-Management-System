package com.example.hostel.service.sclass;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.hostel.entity.UserEntity;
import com.example.hostel.repository.UserRepository;
import com.example.hostel.service.sinterface.UserServiceI;

@Service
public class UserService implements UserServiceI {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserEntity createUser(UserEntity user) {
        UserEntity create = new UserEntity();

        create.setName(user.getName());
        create.setEmail(user.getEmail());
        create.setUsername(user.getUsername());
        create.setPassword(passwordEncoder.encode(user.getPassword()));

        String role = (user.getRole() != null && !user.getRole().isBlank())
                ? user.getRole().trim().toUpperCase()
                : "USER";
        if (role.startsWith("ROLE_")) {
            role = role.substring(5);
        }
        create.setRole(role);

        return userRepository.save(create);
    }

    @Override
    public List<UserEntity> getUsers() {
        return userRepository.findAll();
    }
}
