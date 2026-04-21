package com.sebastiankline.company_portal.service;

import com.sebastiankline.company_portal.dto.LoginRequest;
import com.sebastiankline.company_portal.dto.LoginResponse;
import com.sebastiankline.company_portal.model.User;
import com.sebastiankline.company_portal.repository.UserRepository;
import com.sebastiankline.company_portal.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail());

        if (user != null && user.getPassword().equals(loginRequest.getPassword())) { // If passwords match...
            String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name()); // .name() is needed to turn getRole (ENUM) into a String
            LoginResponse response = new LoginResponse();

            response.setToken(token);
            response.setRole(user.getRole().name());

            return response;
        }

        return null;

    }

}
