package com.finance.backend.controller;

import com.finance.backend.dto.RegistrationDto;
import com.finance.backend.dto.UserDto;
import com.finance.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@RequestBody RegistrationDto dto) {
        log.info("Registering user: {}", dto.getUsername());
        return ResponseEntity.ok(userService.register(dto));
    }

    @GetMapping("/login")
    public ResponseEntity<UserDto> login() {
        log.info("User login requested");
        // Because of HTTP Basic, user is already authenticated here
        return ResponseEntity.ok(userService.mapToDto(userService.getCurrentUser()));
    }
}
