package com.sebastiankline.company_portal.controller;

import com.sebastiankline.company_portal.dto.UserResponse;
import com.sebastiankline.company_portal.model.Role;
import com.sebastiankline.company_portal.model.User;
import com.sebastiankline.company_portal.security.JwtUtil;
import com.sebastiankline.company_portal.service.UserService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController // Tells Spring this handles API requests
@RequestMapping("/users") // Every route starts with /users
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // POST
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody User user) {
        User createdUser = userService.createUser(user);

        if (createdUser == null) {
            return ResponseEntity.status(409).build();
        }

        return ResponseEntity.ok(userService.mapToUserResponse(createdUser));
    }

    // GET
    @GetMapping
    public List<UserResponse> getAllUsers() {
        List<User> users = userService.getAllUsers();

        List<UserResponse> responseList = new ArrayList<>();

        for(User user : users) {
            responseList.add(userService.mapToUserResponse(user));
        }

        return responseList;

    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(userService.mapToUserResponse(user));
    }
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName(); // the logged-in user info and the principal name

        User user = userService.getUserByEmail(email);

        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        return ResponseEntity.ok(userService.mapToUserResponse(user));
    }

    // PUT
    @PutMapping("/{id}/role")
    public ResponseEntity<UserResponse> updateUserRole(@PathVariable Long id, @RequestBody Role role) {
        User updatedUser = userService.updateUserRole(id, role);

        if (updatedUser == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(userService.mapToUserResponse(updatedUser));

    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}