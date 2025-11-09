package com.example.gajikaryawanannisa; // HARUS SAMA DENGAN PACKAGE ANDA

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class PetunjukActivityAnnisa extends AppCompatActivity {

    private Button btkembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Menghubungkan Activity ini dengan layout XML
        setContentView(R.layout.activity_petunjuk_annisa);

        // 1. Inisialisasi Tombol Kembali
        // PASTIKAN ID btkembali ADA di activity_petunjuk_annisa.xml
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