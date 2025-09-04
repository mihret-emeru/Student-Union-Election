package com.example.thelast_android_project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thelast_android_project.api.ApiClient;
import com.example.thelast_android_project.api.ApiService;
import com.example.thelast_android_project.models.LoginRequest;
import com.example.thelast_android_project.models.LoginResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText etUniversityId, etPassword;
    private Button btnLogin, btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUniversityId = findViewById(R.id.etStudentId); // ID in layout should still be etStudentId
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnSignUp = findViewById(R.id.btnSignUp);

        btnLogin.setOnClickListener(v -> {
            String universityId = etUniversityId.getText().toString().trim();
            String password = etPassword.getText().toString();

            if (universityId.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Please enter both University ID and Password", Toast.LENGTH_SHORT).show();
                return;
            }

            loginUser(universityId, password);
        });

        btnSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class); // sign-up screen
            startActivity(intent);
        });
    }
    private void loginUser(String universityId, String password) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<LoginResponse> call = apiService.loginUser(new LoginRequest(universityId, password));

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse loginResponse = response.body();
                    if (loginResponse.isSuccess()) {
                        Toast.makeText(LoginActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();

                        // Save universityId to SharedPreferences here
                        getSharedPreferences("MyPrefs", MODE_PRIVATE)
                                .edit()
                                .putString("university_id", universityId)
                                .apply();

                        Intent intent = new Intent(LoginActivity.this, CandidateListActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(LoginActivity.this, loginResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(LoginActivity.this, "Please enter the correct university ID and password", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }}
