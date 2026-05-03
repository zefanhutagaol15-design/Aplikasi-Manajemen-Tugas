package com.example.aplikasimanajementugas;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.aplikasimanajementugas.adapter.TugasAdapter;
import com.example.aplikasimanajementugas.databinding.ActivityDashboardBinding;
import com.example.aplikasimanajementugas.model.Tugas;
import com.example.aplikasimanajementugas.network.RetrofitClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DashboardActivity extends AppCompatActivity implements TugasAdapter.OnItemClickListener {
    private ActivityDashboardBinding binding;
    private List<Tugas> tugasList = new ArrayList<>();
    private TugasAdapter adapter;
    private int idUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            binding = ActivityDashboardBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());

            idUser = getIntent().getIntExtra("id_user", 0);
            Log.d("DEBUG_APP", "ID User masuk: " + idUser);

            adapter = new TugasAdapter(this, tugasList, this);
            binding.rvDashboardTugas.setLayoutManager(new LinearLayoutManager(this));
            binding.rvDashboardTugas.setAdapter(adapter);

            // Proteksi Navigasi agar tidak null
            setupNavigation();

            binding.fabTambahTugas.setOnClickListener(v -> {
                Intent intent = new Intent(this, TambahTugasActivity.class);
                intent.putExtra("id_user", idUser);
                intent.putExtra("is_edit", false);
                startActivity(intent);
            });

            loadTugas();
        } catch (Exception e) {
            Log.e("DEBUG_CRASH", "Error di onCreate: " + e.getMessage());
        }
    }

    private void setupNavigation() {
        View navMatkul = findViewById(R.id.tvNavMatkul);
        View navLogout = findViewById(R.id.tvNavLogout);

        if (navMatkul != null) {
            navMatkul.setOnClickListener(v -> {
                Intent intent = new Intent(this, MataKuliahActivity.class);
                intent.putExtra("id_user", idUser);
                startActivity(intent);
            });
        }

        if (navLogout != null) {
            navLogout.setOnClickListener(v -> {
                startActivity(new Intent(this, LoginActivity.class));
                finishAffinity();
            });
        }
    }

    private void loadTugas() {
        if (idUser == 0) return;

        RetrofitClient.getApiService().getTugas(idUser).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    try {
                        JsonObject body = response.body();
                        if (body.has("data") && !body.get("data").isJsonNull()) {
                            JsonArray array = body.getAsJsonArray("data");
                            tugasList.clear();
                            for (JsonElement element : array) {
                                JsonObject obj = element.getAsJsonObject();
                                // PROTEKSI NULL: Cek setiap field sebelum ambil string
                                String judul = obj.has("judul_tugas") ? obj.get("judul_tugas").getAsString() : "-";
                                String deskripsi = (obj.has("deskripsi") && !obj.get("deskripsi").isJsonNull()) ? obj.get("deskripsi").getAsString() : "";
                                String deadline = obj.has("deadline") ? obj.get("deadline").getAsString() : "-";
                                String status = obj.has("status") ? obj.get("status").getAsString() : "Belum";
                                String matkul = (obj.has("nama_matkul") && !obj.get("nama_matkul").isJsonNull()) ? obj.get("nama_matkul").getAsString() : "Umum";

                                tugasList.add(new Tugas(
                                        obj.get("id_tugas").getAsInt(),
                                        judul, deskripsi, deadline, status, matkul
                                ));
                            }
                            adapter.notifyDataSetChanged();
                            binding.tvJumlahAktif.setText(tugasList.size() + " Tugas Aktif");
                        }
                    } catch (Exception e) {
                        Log.e("DEBUG_CRASH", "Error Parsing: " + e.getMessage());
                    }
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Log.e("DEBUG_CRASH", "Koneksi Gagal: " + t.getMessage());
            }
        });
    }

    @Override public void onEditClick(Tugas tugas) {
        Intent intent = new Intent(this, TambahTugasActivity.class);
        intent.putExtra("id_user", idUser);
        intent.putExtra("is_edit", true);
        intent.putExtra("data_tugas", tugas);
        startActivity(intent);
    }

    @Override public void onDeleteClick(Tugas tugas) {
        RetrofitClient.getApiService().hapusTugas(tugas.getId_tugas()).enqueue(new Callback<JsonObject>() {
            @Override public void onResponse(Call<JsonObject> call, Response<JsonObject> response) { loadTugas(); }
            @Override public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }

    @Override protected void onResume() {
        super.onResume();
        loadTugas();
    }
}