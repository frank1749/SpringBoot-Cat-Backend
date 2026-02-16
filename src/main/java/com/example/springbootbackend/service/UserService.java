package com.example.springbootbackend.service;

import com.example.springbootbackend.dto.UserRegisterRequest;
import com.example.springbootbackend.model.User;

public interface UserService {
    User login(String email, String password);
    User register(UserRegisterRequest request);
}

