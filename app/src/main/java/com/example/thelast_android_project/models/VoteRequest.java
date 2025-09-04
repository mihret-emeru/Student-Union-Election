package com.example.thelast_android_project.models;

public class VoteRequest {
    private String university_id;
    private int candidate_id;

    public VoteRequest(String university_id, int candidate_id) {
        this.university_id = university_id;
        this.candidate_id = candidate_id;
    }

    // Getters
    public String getUniversity_id() {
        return university_id;
    }

    public int getCandidate_id() {
        return candidate_id;
    }

    // Setters (optional, depending on Gson usage)
    public void setUniversity_id(String university_id) {
        this.university_id = university_id;
    }

    public void setCandidate_id(int candidate_id) {
        this.candidate_id = candidate_id;
    }
}
