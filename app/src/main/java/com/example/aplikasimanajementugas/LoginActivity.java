package com.example.aplikasimanajementugas;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.aplikasimanajementugas.databinding.ActivityLoginBinding;
import com.example.aplikasimanajementugas.network.RetrofitClient;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Tombol Login
        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String pass = binding.etPassword.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Email dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Bukti tombol bisa diklik
            Toast.makeText(this, "Mencoba menghubungkan...", Toast.LENGTH_SHORT).show();
            loginProses(email, pass);
        });

        // Link Registrasi
        binding.tvRegisterLink.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }

    private void loginProses(String email, String pass) {
        JsonObject body = new JsonObject();
        body.addProperty("email", email);
        body.addProperty("password", pass);

        RetrofitClient.getApiService().login(body).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    JsonObject res = response.body();
                    String status = res.get("status").getAsString();

                    if (status.equals("success")) {
                        int idDariDb = res.get("id_user").getAsInt();
                        String nama = res.get("nama").getAsString();

                        Toast.makeText(LoginActivity.this, "Selamat Datang, " + nama, Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                        intent.putExtra("id_user", idDariDb);
                        startActivity(intent);
                        finish();
                    } else {
                        String msg = res.has("message") ? res.get("message").getAsString() : "Gagal Login";
                        Toast.makeText(LoginActivity.this, msg, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(LoginActivity.this, "Server bermasalah!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Log.e("DEBUG_LOGIN", "Error: " + t.getMessage());
                Toast.makeText(LoginActivity.this, "Koneksi Gagal/Time Out!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}