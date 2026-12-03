package com.example.lab05_01;

public class LoginResponse {
    private String status;
    private String message;
    private int id;
    private String username;
    private int role;

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getRole() {
        return role;
    }
}
