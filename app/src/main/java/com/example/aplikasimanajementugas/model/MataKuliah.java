package com.example.aplikasimanajementugas.model;

public class MataKuliah {
    private int id_matkul;
    private String nama_matkul;
    private String dosen;

    public MataKuliah(int id_matkul, String nama_matkul, String dosen) {
        this.id_matkul = id_matkul;
        this.nama_matkul = nama_matkul;
        this.dosen = dosen;
    }

    public int getId_matkul() { return id_matkul; }
    public String getNama_matkul() { return nama_matkul; }
    public String getDosen() { return dosen; }

    @Override
    public String toString() {
        return nama_matkul; // Ini yang akan muncul di Spinner
    }
}