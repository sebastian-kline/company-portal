package com.sebastiankline.company_portal.controller;

import com.sebastiankline.company_portal.dto.LoginRequest;
import com.sebastiankline.company_portal.dto.LoginResponse;
import com.sebastiankline.company_portal.model.User;
import com.sebastiankline.company_portal.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // POST a login
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) { // ResponseEntity allows control over status codes and response body
        LoginResponse response = authService.login(loginRequest);
        if(response != null) {
            return ResponseEntity.ok(response); // Returns Success if login was valid
        }

        return ResponseEntity.status(401).build(); // Returns 401 Unauthorized if no valid login

    }

}
