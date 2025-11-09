package com.example.gajikaryawanannisa; // GANTI DENGAN NAMA PACKAGE PROYEK ANDA!

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class TentangActivityAnnisa extends AppCompatActivity {

    private Button btkembali; // Variabel untuk tombol Kembali

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Menghubungkan Activity ini dengan layout XML
        // PASTIKAN activity_tentang_annisa.xml ADA DI res/layout/
        setContentView(R.layout.activity_tentang_annisa);

        // 1. Inisialisasi Tombol Kembali
        // PASTIKAN ID XML-nya adalah R.id.btkembali
        btkembali = findViewById(R.id.btkembali);

        // 2. Menambahkan Aksi Klik pada Tombol Kembali
        btkembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Menutup Activity ini
                finish();
            }
        });
    }
}