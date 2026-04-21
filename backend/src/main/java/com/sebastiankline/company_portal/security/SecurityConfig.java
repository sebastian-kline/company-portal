package com.sebastiankline.company_portal.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // Tells Spring this class contains setup rules
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { // The rulebook for which requests are allowed
        http
                .cors(cors -> {}) // Allow CORS handling
                .csrf(csrf -> csrf.disable()) // CSRF is NOT needed
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // Allow same-origin frames
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class) // Place my filter before this built-in Spring Secruity filter
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll() // Allows login route through
                        .requestMatchers("/h2-console/**").permitAll() // Allows anyone to go to /h2-console - would never be used in prod app
                        .requestMatchers(HttpMethod.POST, "/users").hasRole("ADMIN") // Allows admins to create new users
                        .requestMatchers(HttpMethod.GET, "/users").hasRole("ADMIN") // Allows admins to see all users
                        .requestMatchers(HttpMethod.PUT, "/users/*/role").hasRole("ADMIN") // Allows admins to edit user roles
                        .requestMatchers(HttpMethod.DELETE, "/users/*").hasRole("ADMIN") // Allows admins to delete users
                        .requestMatchers(HttpMethod.PUT, "/pto/*/approve").hasAnyRole("MANAGER", "ADMIN") // Allows managers and admins to approve PTO
                        .requestMatchers(HttpMethod.PUT, "/pto/*/deny").hasAnyRole("MANAGER", "ADMIN") // Allows managers and admins to deny PTO
                        .requestMatchers(HttpMethod.GET, "/pto/all").hasAnyRole("MANAGER", "ADMIN") // Allows managers and admin to view all PTO requests
                        .anyRequest().authenticated() // Everything else requires a login
                );

        return http.build();
    }

}
