package com.example.aplikasimanajementugas;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.aplikasimanajementugas.adapter.MataKuliahAdapter;
import com.example.aplikasimanajementugas.databinding.ActivityMataKuliahBinding;
import com.example.aplikasimanajementugas.model.MataKuliah;
import com.example.aplikasimanajementugas.network.RetrofitClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MataKuliahActivity extends AppCompatActivity {
    private ActivityMataKuliahBinding binding;
    private List<MataKuliah> list = new ArrayList<>();
    private MataKuliahAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMataKuliahBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new MataKuliahAdapter(list);
        binding.rvMataKuliah.setLayoutManager(new LinearLayoutManager(this));
        binding.rvMataKuliah.setAdapter(adapter);

        binding.btnTambahMatkul.setOnClickListener(v -> {
            String nama = binding.etNamaMatkul.getText().toString();
            String dosen = binding.etDosen.getText().toString();
            if(!nama.isEmpty() && !dosen.isEmpty()) simpanMatkul(nama, dosen);
        });

        loadMatkul();
    }

    private void loadMatkul() {
        RetrofitClient.getApiService().getAllMatkul().enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    JsonArray array = response.body().getAsJsonArray("data");
                    list.clear();
                    for (JsonElement e : array) {
                        JsonObject o = e.getAsJsonObject();
                        list.add(new MataKuliah(o.get("id_matkul").getAsInt(), o.get("nama_matkul").getAsString(), o.get("dosen").getAsString()));
                    }
                    adapter.notifyDataSetChanged();
                }
            }
            @Override public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }

    private void simpanMatkul(String nama, String dosen) {
        JsonObject json = new JsonObject();
        json.addProperty("nama_matkul", nama);
        json.addProperty("dosen", dosen);
        RetrofitClient.getApiService().tambahMatkul(json).enqueue(new Callback<JsonObject>() {
            @Override public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                binding.etNamaMatkul.setText("");
                binding.etDosen.setText("");
                loadMatkul();
            }
            @Override public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }
}