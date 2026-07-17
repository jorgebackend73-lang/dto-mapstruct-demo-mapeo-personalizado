package com.example.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dto.UserResponse;
import com.example.entity.User;

public interface UserService extends JpaRepository<User, Long> {
    UserResponse getUserById(long id);
}
