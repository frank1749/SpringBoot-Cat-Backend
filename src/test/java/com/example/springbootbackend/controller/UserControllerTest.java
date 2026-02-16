package com.example.springbootbackend.controller;

import com.example.springbootbackend.dto.UserLoginRequest;
import com.example.springbootbackend.dto.UserRegisterRequest;
import com.example.springbootbackend.model.User;
import com.example.springbootbackend.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@DisplayName("UserController Tests")
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;

    @Test
    @DisplayName("POST /users/login - exitoso")
    void testLoginSuccess() throws Exception {
        // Arrange
        UserLoginRequest request = new UserLoginRequest("test@example.com", "password123");
        User user = new User("1", "testuser", "test@example.com", "password123");

        when(userService.login(anyString(), anyString())).thenReturn(user);

        // Act & Assert
        mockMvc.perform(post("/users/login")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.username").value("testuser"))
                .andExpect(jsonPath("$.email").value("test@example.com"));

        verify(userService, times(1)).login("test@example.com", "password123");
    }

    @Test
    @DisplayName("POST /users/login - usuario no encontrado")
    void testLoginUserNotFound() throws Exception {
        // Arrange
        UserLoginRequest request = new UserLoginRequest("nonexistent@example.com", "password123");
        when(userService.login(anyString(), anyString()))
                .thenThrow(new RuntimeException("Usuario no encontrado con email: nonexistent@example.com"));

        // Act & Assert
        mockMvc.perform(post("/users/login")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isInternalServerError());

        verify(userService, times(1)).login("nonexistent@example.com", "password123");
    }

    @Test
    @DisplayName("POST /users/login - validación fallida (email vacío)")
    void testLoginValidationFailed() throws Exception {
        // Arrange
        UserLoginRequest request = new UserLoginRequest("", "password123");

        // Act & Assert
        mockMvc.perform(post("/users/login")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

        verify(userService, never()).login(anyString(), anyString());
    }

    @Test
    @DisplayName("POST /users/register - exitoso")
    void testRegisterSuccess() throws Exception {
        // Arrange
        UserRegisterRequest request = new UserRegisterRequest("newuser", "new@example.com", "password123");
        User savedUser = new User("1", "newuser", "new@example.com", "password123");

        when(userService.register(any())).thenReturn(savedUser);

        // Act & Assert
        mockMvc.perform(post("/users/register")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.username").value("newuser"))
                .andExpect(jsonPath("$.email").value("new@example.com"));

        verify(userService, times(1)).register(any());
    }

    @Test
    @DisplayName("POST /users/register - username ya existe")
    void testRegisterUsernameTaken() throws Exception {
        // Arrange
        UserRegisterRequest request = new UserRegisterRequest("existinguser", "new@example.com", "password123");
        when(userService.register(any()))
                .thenThrow(new RuntimeException("El username ya existe: existinguser"));

        // Act & Assert
        mockMvc.perform(post("/users/register")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isInternalServerError());

        verify(userService, times(1)).register(any());
    }

    @Test
    @DisplayName("POST /users/register - validación fallida (email inválido)")
    void testRegisterInvalidEmail() throws Exception {
        // Arrange
        UserRegisterRequest request = new UserRegisterRequest("newuser", "invalid-email", "password123");

        // Act & Assert
        mockMvc.perform(post("/users/register")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

        verify(userService, never()).register(any());
    }

    @Test
    @DisplayName("POST /users/register - validación fallida (password vacío)")
    void testRegisterEmptyPassword() throws Exception {
        // Arrange
        UserRegisterRequest request = new UserRegisterRequest("newuser", "new@example.com", "");

        // Act & Assert
        mockMvc.perform(post("/users/register")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

        verify(userService, never()).register(any());
    }
}

