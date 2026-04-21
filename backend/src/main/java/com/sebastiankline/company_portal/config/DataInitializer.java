package com.sebastiankline.company_portal.config;

import com.sebastiankline.company_portal.model.Role;
import com.sebastiankline.company_portal.model.User;
import com.sebastiankline.company_portal.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

// Creates admin user on startup if there is not one
@Component // Spring auto-loader
public class DataInitializer {

    private final UserRepository userRepository;

    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct // Runs when app starts
    public void init() {
        if (userRepository.findByEmail("admin@company.com") == null) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setEmail("admin@company.com");
            admin.setPassword("test123");
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);

            System.out.println("Default admin user created.");

        }
    }

}
