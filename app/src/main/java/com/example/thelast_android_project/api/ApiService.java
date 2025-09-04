package com.example.thelast_android_project.api;

import com.example.thelast_android_project.models.Candidate;
import com.example.thelast_android_project.models.LoginRequest;
import com.example.thelast_android_project.models.LoginResponse;
import com.example.thelast_android_project.models.RegisterRequest;
import com.example.thelast_android_project.models.RegisterResponse;
import com.example.thelast_android_project.models.VoteRequest;
import com.example.thelast_android_project.models.VoteResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    @POST("api/login/")
    Call<LoginResponse> loginUser(@Body LoginRequest loginRequest);

    @POST("api/register/")
    Call<RegisterResponse> registerUser(@Body RegisterRequest registerRequest);

    @GET("api/candidates/")
    Call<List<Candidate>> getCandidates();

    @POST("api/vote/")
    Call<VoteResponse> vote(@Body VoteRequest voteRequest);  // Corrected
}
