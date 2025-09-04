package com.example.thelast_android_project.models;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {

    // Track if login was successful
    @SerializedName("success")
    private boolean success;

    // Token received after login
    @SerializedName("token")
    private String token;

    // Optional message from server
    @SerializedName("message")
    private String message;

    // Getter for success status
    public boolean isSuccess() {
        return success;
    }

    // Getter for token
    public String getToken() {
        return token;
    }

    // Getter for message
    public String getMessage() {
        return message;
    }
}
