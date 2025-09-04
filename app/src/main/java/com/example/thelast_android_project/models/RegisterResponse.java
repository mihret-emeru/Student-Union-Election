package com.example.thelast_android_project.models;

public class RegisterResponse {
    private String message;

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return message != null && message.toLowerCase().contains("success");
    }
}
