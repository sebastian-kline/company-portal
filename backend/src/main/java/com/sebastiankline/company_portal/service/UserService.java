package com.sebastiankline.company_portal.service;

import com.sebastiankline.company_portal.dto.UserResponse;
import com.sebastiankline.company_portal.model.Role;
import com.sebastiankline.company_portal.model.User;
import com.sebastiankline.company_portal.repository.PtoRequestRepository;
import com.sebastiankline.company_portal.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Tells Spring this is a Service Component
public class UserService {

    private final PtoRequestRepository ptoRequestRepository;
    private UserRepository userRepository;

    public UserService(UserRepository userRepository, PtoRequestRepository ptoRequestRepository) {
        this.userRepository = userRepository;
        this.ptoRequestRepository = ptoRequestRepository;
    }

    // CREATE a new User
    public User createUser(User user) {
        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser != null) {
            return null;
        }

        return userRepository.save(user);
    }

    // GET all Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    // GET one User
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    // GET User by email
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // PUT User Role
    public User updateUserRole(Long id, Role role) {
        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return null;
        }

        user.setRole(role);

        return userRepository.save(user);

    }

    // DELETE User
    @Transactional
    public boolean deleteUser(Long id) {
        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return false; // User not found
        }

        ptoRequestRepository.deleteByUserId(id);
        userRepository.delete(user);
        return true; // User deleted
    }

    // Method to clean up code
    public UserResponse mapToUserResponse(User user) {
        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());

        return response;
    }

}
