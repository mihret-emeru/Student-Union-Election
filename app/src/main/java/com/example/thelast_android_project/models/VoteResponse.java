package com.example.thelast_android_project.models;

import com.google.gson.annotations.SerializedName;

public class VoteResponse {
    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
