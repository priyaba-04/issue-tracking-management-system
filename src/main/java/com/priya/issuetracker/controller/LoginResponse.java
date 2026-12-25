
package com.priya.issuetracker.controller;

public class LoginResponse {

    private String token;
    private String message;
    private String username;
    private String role;

    public LoginResponse(
            String token,
            String message,
            String username,
            String role) {

        this.token = token;
        this.message = message;
        this.username = username;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getMessage() {
        return message;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
