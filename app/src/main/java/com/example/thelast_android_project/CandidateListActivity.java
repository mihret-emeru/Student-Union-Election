package com.example.thelast_android_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thelast_android_project.adapters.CandidateAdapter;
import com.example.thelast_android_project.api.ApiService;
import com.example.thelast_android_project.models.Candidate;
import com.example.thelast_android_project.models.VoteRequest;
import com.example.thelast_android_project.models.VoteResponse;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CandidateListActivity extends AppCompatActivity {

    private static final String BASE_URL = "http://10.0.2.2:8000/";
    private static final String PREFS_NAME = "MyPrefs";
    private static final String KEY_UNIVERSITY_ID = "university_id";
    private static final String KEY_USER_VOTED = "user_has_voted";

    private RecyclerView recyclerView;
    private List<Candidate> candidateList = new ArrayList<>();
    private CandidateAdapter adapter;
    private ApiService apiService;
    private boolean userHasVoted = false;

    private final CandidateAdapter.OnItemClickListener candidateListener = new CandidateAdapter.OnItemClickListener() {
        @Override
        public void onItemClick(Candidate candidate) {
            Toast.makeText(CandidateListActivity.this, "Clicked: " + candidate.getFullName(), Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onVoteClick(Candidate candidate) {
            if (userHasVoted) {
                Toast.makeText(CandidateListActivity.this, "You have already voted.", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(CandidateListActivity.this)
                    .setTitle("Confirm Vote")
                    .setMessage("Are you sure you want to vote for " + candidate.getFullName() + "?")
                    .setPositiveButton("Yes", (dialog, which) -> voteForCandidate(candidate))
                    .setNegativeButton("No", null)
                    .show();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_candidate_list);

        recyclerView = findViewById(R.id.recyclerViewCandidates);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        userHasVoted = getUserHasVoted();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);

        adapter = new CandidateAdapter(this, candidateList, candidateListener, userHasVoted);
        recyclerView.setAdapter(adapter);

        fetchCandidatesFromBackend();
    }

    private void fetchCandidatesFromBackend() {
        apiService.getCandidates().enqueue(new Callback<List<Candidate>>() {
            @Override
            public void onResponse(Call<List<Candidate>> call, Response<List<Candidate>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    candidateList.clear();
                    candidateList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(CandidateListActivity.this, "Failed to load candidates", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Candidate>> call, Throwable t) {
                Toast.makeText(CandidateListActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void voteForCandidate(Candidate candidate) {
        String userId = getUserUniversityId();

        if (userId == null) {
            Toast.makeText(this, "User not logged in!", Toast.LENGTH_SHORT).show();
            return;
        }

        VoteRequest voteRequest = new VoteRequest(userId, candidate.getId());
        apiService.vote(voteRequest).enqueue(new Callback<VoteResponse>() {
            @Override
            public void onResponse(Call<VoteResponse> call, Response<VoteResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        saveUserHasVoted(true);
                        userHasVoted = true;

                        // Navigate to ThankYouActivity
                        Intent intent = new Intent(CandidateListActivity.this, ThankYouActivity.class);
                        startActivity(intent);
                        finish(); // Optional: finish current activity
                    } else {
                        Toast.makeText(CandidateListActivity.this,
                                "Vote failed: " + response.body().getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                } else if (response.code() == 403) {
                    Toast.makeText(CandidateListActivity.this, "You already voted.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(CandidateListActivity.this,
                            "Vote failed: " + (response.body() != null ? response.body().getMessage() : "Unknown error"),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<VoteResponse> call, Throwable t) {
                Toast.makeText(CandidateListActivity.this, "Vote error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String getUserUniversityId() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        return prefs.getString(KEY_UNIVERSITY_ID, null);
    }

    private boolean getUserHasVoted() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        return prefs.getBoolean(KEY_USER_VOTED, false);
    }

    private void saveUserHasVoted(boolean voted) {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_USER_VOTED, voted).apply();
    }
}
