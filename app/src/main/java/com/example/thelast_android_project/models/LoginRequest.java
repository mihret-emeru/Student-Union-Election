package com.example.thelast_android_project.models;

import com.google.gson.annotations.SerializedName;

public class LoginRequest {
    @SerializedName("university_id")  // match Django field name
    private String universityId;

    @SerializedName("password")
    private String password;

    public LoginRequest(String universityId, String password) {
        this.universityId = universityId;
        this.password = password;
    }

    public String getUniversityId() {
        return universityId;
    }

    public String getPassword() {
        return password;
    }
}
