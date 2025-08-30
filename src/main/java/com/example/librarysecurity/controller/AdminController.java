package com.example.librarysecurity.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @DeleteMapping("/books/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> deleteBook(@PathVariable Long id) {
        return Map.of("deletedId", id, "message", "Book deleted (mock)");
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Map<String, String>> users() {
        return List.of(
                Map.of("username", "admin", "roles", "ADMIN"),
                Map.of("username", "librarian", "roles", "LIBRARIAN"),
                Map.of("username", "student", "roles", "STUDENT"),
                Map.of("username", "guest", "roles", "GUEST")
        );
    }

    @GetMapping("/reports")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, String> reports(Authentication auth) {
        return Map.of("report", "System OK", "requestedBy", auth.getName());
    }
}
