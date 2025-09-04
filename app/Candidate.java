// Candidate.java
package com.example.moonvotingapp.models;

public class Candidate {
    private String name, imageUrl;
    private int id;

    public Candidate(String name, String imageUrl, int id) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.id = id;
    }

    public String getName() { return name; }
    public String getImageUrl() { return imageUrl; }
    public int getId() { return id; }
}
