package com.sebastiankline.company_portal.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private final SecretKey key = Keys.hmacShaKeyFor( // The signing key (think of it like an authentic NHL jersey stamp)
            "my-super-secret-key-my-super-secret-key".getBytes() // Should never be hard-coded in a prod app
    );

    public String generateToken(String email, String role) { // Creates a token for that user
        return Jwts.builder()
                .subject(email) // Stores who the token belongs to
                .claim("role", role) // Stores what role the user has
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // Makes the token expire in 1 hour
                .signWith(key) // Signs the key - so it can be trusted later
                .compact();
    }

    public String extractEmail(String token) {
        return Jwts.parser() // Starts reading the JWT
                .verifyWith(key) // Checks that it was signed with the SecretKey
                .build()
                .parseSignedClaims(token) // Reads the token
                .getPayload()
                .getSubject(); // Gets the email from the token (email is stored as the subject)
    }

    public String extractRole(String token) {
        return Jwts.parser() // Starts reading the JWT
                .verifyWith(key) // Checks that it was signed with the SecretKey
                .build()
                .parseSignedClaims(token) // Reads the token
                .getPayload()
                .get("role", String.class); // Gets the role from the token (stored as a custom claim)
    }

}
