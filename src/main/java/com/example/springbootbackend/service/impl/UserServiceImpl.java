package com.example.springbootbackend.service.impl;

import com.example.springbootbackend.dto.UserRegisterRequest;
import com.example.springbootbackend.model.User;
import com.example.springbootbackend.repository.UserRepository;
import com.example.springbootbackend.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + email));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Contraseña incorrecta para el usuario: " + email);
        }

        return user;
    }

    @Override
    public User register(UserRegisterRequest request) {
        userRepository.findByUsername(request.getUsername())
                .ifPresent(user -> {
                    throw new RuntimeException("El username ya existe: " + request.getUsername());
                });

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(request.getPassword());

        return userRepository.save(newUser);
    }
}

