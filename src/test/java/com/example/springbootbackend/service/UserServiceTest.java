package com.example.springbootbackend.service;

import com.example.springbootbackend.dto.UserRegisterRequest;
import com.example.springbootbackend.model.User;
import com.example.springbootbackend.repository.UserRepository;
import com.example.springbootbackend.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@DisplayName("UserService Tests")
class UserServiceTest {

    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userService = new UserServiceImpl(userRepository);
    }

    @Test
    @DisplayName("Login exitoso")
    void testLoginSuccess() {
        // Arrange
        String email = "test@example.com";
        String password = "password123";
        User mockUser = new User("1", "testuser", email, password);
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(mockUser));

        // Act
        User result = userService.login(email, password);

        // Assert
        assertNotNull(result);
        assertEquals(email, result.getEmail());
        assertEquals(password, result.getPassword());
        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    @DisplayName("Login fallido - usuario no existe")
    void testLoginFailedUserNotFound() {
        // Arrange
        String email = "nonexistent@example.com";
        String password = "password123";
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> userService.login(email, password));
        assertEquals("Usuario no encontrado con email: " + email, exception.getMessage());
        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    @DisplayName("Login fallido - contraseña incorrecta")
    void testLoginFailedWrongPassword() {
        // Arrange
        String email = "test@example.com";
        String correctPassword = "password123";
        String wrongPassword = "wrongpassword";
        User mockUser = new User("1", "testuser", email, correctPassword);
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(mockUser));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> userService.login(email, wrongPassword));
        assertEquals("Contraseña incorrecta para el usuario: " + email, exception.getMessage());
        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    @DisplayName("Registro exitoso")
    void testRegisterSuccess() {
        // Arrange
        UserRegisterRequest request = new UserRegisterRequest("newuser", "new@example.com", "password123");
        User newUser = new User(null, "newuser", "new@example.com", "password123");
        User savedUser = new User("1", "newuser", "new@example.com", "password123");

        when(userRepository.findByUsername("newuser")).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // Act
        User result = userService.register(request);

        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        assertEquals("newuser", result.getUsername());
        assertEquals("new@example.com", result.getEmail());
        verify(userRepository, times(1)).findByUsername("newuser");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    @DisplayName("Registro fallido - username ya existe")
    void testRegisterFailedUsernameExists() {
        // Arrange
        UserRegisterRequest request = new UserRegisterRequest("existinguser", "new@example.com", "password123");
        User existingUser = new User("1", "existinguser", "existing@example.com", "password123");
        when(userRepository.findByUsername("existinguser")).thenReturn(Optional.of(existingUser));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> userService.register(request));
        assertEquals("El username ya existe: existinguser", exception.getMessage());
        verify(userRepository, times(1)).findByUsername("existinguser");
        verify(userRepository, never()).save(any(User.class));
    }
}

