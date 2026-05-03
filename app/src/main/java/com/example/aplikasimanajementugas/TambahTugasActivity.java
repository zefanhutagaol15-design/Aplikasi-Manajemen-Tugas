package com.example.aplikasimanajementugas;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.aplikasimanajementugas.databinding.ActivityTambahTugasBinding;
import com.example.aplikasimanajementugas.model.MataKuliah;
import com.example.aplikasimanajementugas.model.Tugas;
import com.example.aplikasimanajementugas.network.RetrofitClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TambahTugasActivity extends AppCompatActivity {
    private ActivityTambahTugasBinding binding;
    private List<MataKuliah> listMatkul = new ArrayList<>();
    private int idUser;
    private boolean isEdit;
    private Tugas tugasEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTambahTugasBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        idUser = getIntent().getIntExtra("id_user", 0);
        isEdit = getIntent().getBooleanExtra("is_edit", false);

        if (isEdit) {
            tugasEdit = (Tugas) getIntent().getSerializableExtra("data_tugas");
            binding.etJudulTugas.setText(tugasEdit.getJudul_tugas());
            binding.etDeskripsi.setText(tugasEdit.getDeskripsi());
            binding.etDeadline.setText(tugasEdit.getDeadline());
        }

        binding.etDeadline.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                binding.etDeadline.setText(year + "-" + (month + 1) + "-" + dayOfMonth);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        binding.btnSimpanTugas.setOnClickListener(v -> simpan());
        loadMatkul();
    }

    private void loadMatkul() {
        RetrofitClient.getApiService().getAllMatkul().enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    JsonArray array = response.body().getAsJsonArray("data");
                    listMatkul.clear();
                    for (JsonElement e : array) {
                        JsonObject o = e.getAsJsonObject();
                        listMatkul.add(new MataKuliah(o.get("id_matkul").getAsInt(), o.get("nama_matkul").getAsString(), ""));
                    }
                    ArrayAdapter<MataKuliah> adapter = new ArrayAdapter<>(TambahTugasActivity.this, android.R.layout.simple_spinner_item, listMatkul);
                    binding.spinnerMatkul.setAdapter(adapter);
                }
            }
            @Override public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }

    private void simpan() {
        MataKuliah m = (MataKuliah) binding.spinnerMatkul.getSelectedItem();
        if (m == null) return;

        JsonObject json = new JsonObject();
        json.addProperty("id_user", idUser);
        json.addProperty("id_matkul", m.getId_matkul());
        json.addProperty("judul_tugas", binding.etJudulTugas.getText().toString());
        json.addProperty("deskripsi", binding.etDeskripsi.getText().toString());
        json.addProperty("deadline", binding.etDeadline.getText().toString());
        json.addProperty("status", binding.spinnerStatus.getSelectedItem().toString());

        if (isEdit) json.addProperty("id_tugas", tugasEdit.getId_tugas());

        Call<JsonObject> call = isEdit ? RetrofitClient.getApiService().updateTugas(json) : RetrofitClient.getApiService().tambahTugas(json);
        call.enqueue(new Callback<JsonObject>() {
            @Override public void onResponse(Call<JsonObject> call, Response<JsonObject> response) { finish(); }
            @Override public void onFailure(Call<JsonObject> call, Throwable t) {}
        });
    }
}