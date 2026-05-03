package com.example.aplikasimanajementugas.model;

public class User {
    private int id_user;
    private String nama;
    private String email;

    public User(int id_user, String nama, String email) {
        this.id_user = id_user;
        this.nama = nama;
        this.email = email;
    }

    public int getId_user() { return id_user; }
    public String getNama() { return nama; }
    public String getEmail() { return email; }
}