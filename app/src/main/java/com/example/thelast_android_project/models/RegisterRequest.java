package com.example.thelast_android_project.models;

public class RegisterRequest {
    private String university_id;
    private String first_name;
    private String last_name;
    private String department;
    private String password;
    private String confirm_password;

    public RegisterRequest(String university_id, String first_name, String last_name, String department, String password, String confirm_password) {
        this.university_id = university_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.department = department;
        this.password = password;
        this.confirm_password = confirm_password;
    }

    // Optional: You can add getters/setters if needed
}
