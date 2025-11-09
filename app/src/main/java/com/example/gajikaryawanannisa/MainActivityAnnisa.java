package com.example.gajikaryawanannisa;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivityAnnisa extends AppCompatActivity {

    // Deklarasi 4 variabel Button sesuai dengan nama di baris 13 Anda:
    private Button btnGajiPegawaiAnnisa, btnPetunjukAnnisa, btnTentang, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Pastikan nama layout sudah benar
        setContentView(R.layout.activity_main_annisa);

        // 1. Inisialisasi/Hubungkan variabel dengan ID XML (button, button2, button3, button4)
        // Kita menggunakan variabel yang dideklarasikan di Java, dihubungkan ke ID XML.
        btnGajiPegawaiAnnisa = findViewById(R.id.button);  // ID XML: button
        btnPetunjukAnnisa = findViewById(R.id.button2);   // ID XML: button2
        btnTentang = findViewById(R.id.button3);          // ID XML: button3
        btnExit = findViewById(R.id.button4);             // ID XML: button4


        // 2. Listener untuk tombol Gaji Pegawai (btnGajiPegawaiAnnisa)
        btnGajiPegawaiAnnisa.setOnClickListener(v -> {
            Intent intentGaji = new Intent(MainActivityAnnisa.this, GajiPegawaiAnnisa.class);
            startActivity(intentGaji);
        });

        // 3. Listener untuk Petunjuk (MENGGUNAKAN btnPetunjukAnnisa)
        btnPetunjukAnnisa.setOnClickListener(v -> {
            Intent intentPetunjuk = new Intent(MainActivityAnnisa.this, PetunjukActivityAnnisa.class);
            startActivity(intentPetunjuk);
        });

        // 4. Listener untuk Tentang (MENGGUNAKAN btnTentang)
        btnTentang.setOnClickListener(v -> {
            Intent intentTentang = new Intent(MainActivityAnnisa.this, TentangActivityAnnisa.class);
            startActivity(intentTentang);
        });

        // 5. Listener untuk Exit (MENGGUNAKAN btnExit)
        btnExit.setOnClickListener(v -> {
            finishAffinity();
            System.exit(0);
        });
    }
}