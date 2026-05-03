package com.example.aplikasimanajementugas;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.aplikasimanajementugas.adapter.TugasAdapter;
import com.example.aplikasimanajementugas.databinding.ActivityDaftarTugasBinding;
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

public class DaftarTugasActivity extends AppCompatActivity implements TugasAdapter.OnItemClickListener {
    private ActivityDaftarTugasBinding binding;
    private List<Tugas> list = new ArrayList<>();
    private TugasAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDaftarTugasBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new TugasAdapter(this, list, this);
        binding.rvDaftarTugas.setLayoutManager(new LinearLayoutManager(this));
        binding.rvDaftarTugas.setAdapter(adapter);

        loadData();
    }

    private void loadData() {
        int idUser = getIntent().getIntExtra("id_user", 0);
        RetrofitClient.getApiService().getTugas(idUser).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    JsonArray array = response.body().getAsJsonArray("data");
                    list.clear();
                    for (JsonElement e : array) {
                        JsonObject o = e.getAsJsonObject();
                        list.add(new Tugas(o.get("id_tugas").getAsInt(), o.get("judul_tugas").getAsString(), "", o.get("deadline").getAsString(), o.get("status").getAsString(), o.get("nama_matkul").getAsString()));
                    }
                    adapter.notifyDataSetChanged();
                }
            }
            @Override public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }

    @Override public void onEditClick(Tugas tugas) { /* Logika sama dengan Dashboard */ }
    @Override public void onDeleteClick(Tugas tugas) { /* Logika sama dengan Dashboard */ }
}