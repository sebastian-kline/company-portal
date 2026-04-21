package com.sebastiankline.company_portal.dto;

public class LoginRequest {

    private String email;
    private String password;

    public LoginRequest() {

    }

    // GETTERS AND SETTERS
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

}