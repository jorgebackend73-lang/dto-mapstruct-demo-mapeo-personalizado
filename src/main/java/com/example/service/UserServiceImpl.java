package com.example.service;

import org.springframework.stereotype.Service;

import com.example.dao.UserDao;
import com.example.dto.UserResponse;
import com.example.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final UserMapper userMapper;

    @Override
    public UserResponse getUserById(long id) {
        User user = userDao.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!!!"));

        return userMapper.mapUserToUserResponse(user);
    }
}
