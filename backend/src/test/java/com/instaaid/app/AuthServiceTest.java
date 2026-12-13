package com.instaaid.app;

import com.instaaid.app.dto.RegisterRequest;
import com.instaaid.app.entity.User;
import com.instaaid.app.repository.UserRepository;
import com.instaaid.app.service.AuthService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @org.mockito.Spy
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @InjectMocks
    private AuthService authService;

    @Test
    void shouldHashPasswordAndPersistUser() {
        RegisterRequest request = new RegisterRequest();
        request.setFullName("Alice Smith");
        request.setEmail("alice@example.com");
        request.setPassword("Password123!");
        request.setRole("PATIENT");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setEmail("alice@example.com");
        savedUser.setFullName("Alice Smith");
        savedUser.setPassword(new BCryptPasswordEncoder().encode("Password123!"));
        savedUser.setRole(User.Role.PATIENT);

        when(userRepository.existsByEmail("alice@example.com")).thenReturn(false);
        when(passwordEncoder.encode("Password123!")).thenReturn(new BCryptPasswordEncoder().encode("Password123!"));
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = authService.register(request);

        assertNotNull(result);
        assertEquals("alice@example.com", result.getEmail());
        assertEquals(User.Role.PATIENT, result.getRole());
        assertNotEquals("Password123!", result.getPassword());
        assertTrue(new BCryptPasswordEncoder().matches("Password123!", result.getPassword()));
    }
}
