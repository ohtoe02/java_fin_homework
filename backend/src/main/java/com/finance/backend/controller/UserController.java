package com.finance.backend.controller;

import com.finance.backend.dto.UserDto;
import com.finance.backend.model.Role;
import com.finance.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        log.info("Fetching all users by admin");
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/{id}/toggle-active")
    public ResponseEntity<Void> toggleActive(@PathVariable Long id) {
        log.info("Toggling user active status, id: {}", id);
        userService.toggleActive(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/role")
    public ResponseEntity<Void> changeRole(@PathVariable Long id, @RequestParam Role role) {
        log.info("Changing role for user {}, to {}", id, role);
        userService.changeRole(id, role);
        return ResponseEntity.ok().build();
    }
}
