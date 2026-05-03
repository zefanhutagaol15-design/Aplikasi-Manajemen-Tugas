package com.example.aplikasimanajementugas;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.aplikasimanajementugas.databinding.ActivityRegisterBinding;
import com.example.aplikasimanajementugas.network.RetrofitClient;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {
    private ActivityRegisterBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnRegister.setOnClickListener(v -> {
            String nama = binding.etNama.getText().toString();
            String email = binding.etEmailReg.getText().toString();
            String pass = binding.etPasswordReg.getText().toString();

            if (nama.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Semua kolom wajib diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            JsonObject json = new JsonObject();
            json.addProperty("nama", nama);
            json.addProperty("email", email);
            json.addProperty("password", pass);

            RetrofitClient.getApiService().register(json).enqueue(new Callback<JsonObject>() {
                @Override
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        if (response.body().get("status").getAsString().equals("success")) {
                            Toast.makeText(RegisterActivity.this, "Pendaftaran Berhasil, Silahkan Login", Toast.LENGTH_LONG).show();
                            finish(); // Kembali ke halaman Login
                        } else {
                            Toast.makeText(RegisterActivity.this, response.body().get("message").getAsString(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }
                @Override public void onFailure(Call<JsonObject> call, Throwable t) {
                    Toast.makeText(RegisterActivity.this, "Gagal koneksi server", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}