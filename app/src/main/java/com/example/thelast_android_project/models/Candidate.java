package com.example.thelast_android_project.models;

import com.google.gson.annotations.SerializedName;

public class Candidate {

    @SerializedName("full_name")
    private String name;

    @SerializedName("photo_url")
    private String photoUrl;

    @SerializedName("id")
    private int id;

    public Candidate(String name, String photoUrl, int id) {
        this.name = name;
        this.photoUrl = photoUrl;
        this.id = id;
    }

    public String getFullName() {
        return name;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public int getId() {
        return id;
    }
}
