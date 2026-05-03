package com.example.aplikasimanajementugas.network;

import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

public interface ApiService {

    @POST("register.php")
    Call<JsonObject> register(@Body JsonObject body);

    @POST("login.php")
    Call<JsonObject> login(@Body JsonObject body);

    @GET("mata_kuliah.php")
    Call<JsonObject> getAllMatkul();

    // INI YANG TADI HILANG/BELUM ADA
    @POST("mata_kuliah.php")
    Call<JsonObject> tambahMatkul(@Body JsonObject body);

    @GET("tugas.php")
    Call<JsonObject> getTugas(@Query("id_user") int id_user);

    @POST("tugas.php")
    Call<JsonObject> tambahTugas(@Body JsonObject body);

    @PUT("tugas.php")
    Call<JsonObject> updateTugas(@Body JsonObject body);

    @DELETE("tugas.php")
    Call<JsonObject> hapusTugas(@Query("id_tugas") int id_tugas);
}