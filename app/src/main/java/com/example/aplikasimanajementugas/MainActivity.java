package com.example.aplikasimanajementugas;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Memanggil layout activity_main.xml
        setContentView(R.layout.activity_main);

        // Menunggu 2 detik (Splash Screen) lalu pindah ke LoginActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Agar user tidak bisa kembali ke halaman splash
            }
        }, 2000);
    }
}