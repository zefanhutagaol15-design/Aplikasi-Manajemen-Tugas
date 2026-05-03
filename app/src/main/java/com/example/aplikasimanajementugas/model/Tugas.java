package com.example.aplikasimanajementugas.model;

import java.io.Serializable;

public class Tugas implements Serializable {
    private int id_tugas;
    private int id_user;
    private int id_matkul;
    private String judul_tugas;
    private String deskripsi;
    private String deadline;
    private String status;
    private String nama_matkul;

    public Tugas(int id_tugas, String judul_tugas, String deskripsi, String deadline, String status, String nama_matkul) {
        this.id_tugas = id_tugas;
        this.judul_tugas = judul_tugas;
        this.deskripsi = deskripsi;
        this.deadline = deadline;
        this.status = status;
        this.nama_matkul = nama_matkul;
    }

    public int getId_tugas() { return id_tugas; }
    public int getId_user() { return id_user; }
    public int getId_matkul() { return id_matkul; }
    public String getJudul_tugas() { return judul_tugas; }
    public String getDeskripsi() { return deskripsi; }
    public String getDeadline() { return deadline; }
    public String getStatus() { return status; }
    public String getNama_matkul() { return nama_matkul; }

    public void setId_matkul(int id_matkul) { this.id_matkul = id_matkul; }
}