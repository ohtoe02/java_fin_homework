package com.finance.backend.service;

import com.finance.backend.dto.RegistrationDto;
import com.finance.backend.dto.UserDto;
import com.finance.backend.model.Role;
import com.finance.backend.model.User;
import com.finance.backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void testRegister() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("password")).thenReturn("encoded_pass");

        User savedUser = User.builder()
                .id(1L)
                .username("testuser")
                .password("encoded_pass")
                .role(Role.USER)
                .active(true)
                .build();

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        RegistrationDto dto = new RegistrationDto();
        dto.setUsername("testuser");
        dto.setPassword("password");

        UserDto result = userService.register(dto);

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertEquals(Role.USER, result.getRole());
        assertTrue(result.isActive());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testRegister_UserExists() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(new User()));
        
        RegistrationDto dto = new RegistrationDto();
        dto.setUsername("testuser");
        dto.setPassword("password");

        assertThrows(IllegalArgumentException.class, () -> userService.register(dto));
    }
}
