package com.example.aplikasimanajementugas.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.aplikasimanajementugas.R;
import com.example.aplikasimanajementugas.model.Tugas;
import java.util.List;

public class TugasAdapter extends RecyclerView.Adapter<TugasAdapter.ViewHolder> {
    private Context context;
    private List<Tugas> tugasList;
    private OnItemClickListener listener;

    // Interface untuk menangani klik Edit dan Hapus di Activity
    public interface OnItemClickListener {
        void onEditClick(Tugas tugas);
        void onDeleteClick(Tugas tugas);
    }

    public TugasAdapter(Context context, List<Tugas> tugasList, OnItemClickListener listener) {
        this.context = context;
        this.tugasList = tugasList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Menggunakan layout item_tugas.xml yang sudah dipercantik
        View view = LayoutInflater.from(context).inflate(R.layout.item_tugas, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tugas tugas = tugasList.get(position);

        // Set Data ke UI
        holder.tvJudul.setText(tugas.getJudul_tugas());
        holder.tvMatkul.setText(tugas.getNama_matkul());
        holder.tvDeadline.setText("Deadline: " + tugas.getDeadline());
        holder.tvStatus.setText(tugas.getStatus());

        // LOGIKA PEWARNAAN STATUS (BADGE)
        // Jika Selesai = Hijau, Jika Belum = Merah
        int colorRes;
        if (tugas.getStatus().equalsIgnoreCase("Selesai")) {
            colorRes = R.color.status_selesai;
        } else {
            colorRes = R.color.status_belum;
        }

        // Mengubah warna background badge secara dinamis
        holder.tvStatus.setBackgroundTintList(ColorStateList.valueOf(
                ContextCompat.getColor(context, colorRes)
        ));

        // Event Klik Tombol Edit (Di XML kamu ID-nya btnRegister)
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEditClick(tugas);
        });

        // Event Klik Tombol Hapus
        holder.btnHapus.setOnClickListener(v -> {
            if (listener != null) listener.onDeleteClick(tugas);
        });
    }

    @Override
    public int getItemCount() {
        return tugasList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvMatkul, tvDeadline, tvStatus;
        ImageButton btnEdit, btnHapus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvMatkul = itemView.findViewById(R.id.tvMatkul);
            tvDeadline = itemView.findViewById(R.id.tvDeadline);
            tvStatus = itemView.findViewById(R.id.tvStatus);

            // Perhatikan: btnRegister di sini berfungsi sebagai tombol EDIT sesuai XML kamu
            btnEdit = itemView.findViewById(R.id.btnRegister);
            btnHapus = itemView.findViewById(R.id.btnHapus);
        }
    }
}