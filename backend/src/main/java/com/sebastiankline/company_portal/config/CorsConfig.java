// This file tells the browser which frontend is allowed to talk to the backend (in this case - localhost:5173)
package com.sebastiankline.company_portal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of("http://localhost:5173")); // Allows React App (runs on localhost:5173)
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")); // Allows these types of requests
        configuration.setAllowedHeaders(List.of("*")); // Allows headers

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource(); // Where the rules apply
        source.registerCorsConfiguration("/**", configuration); // Apply the rules above to all endpoints

        return source;

    }

}
