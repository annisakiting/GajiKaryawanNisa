package com.example.gajikaryawanannisa; // Ganti dengan package Anda

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.text.NumberFormat;
import java.util.Locale;

public class GajiPegawaiAnnisa extends AppCompatActivity {

    // Input
    private EditText etGajiPokok, etTunjanganJabatan, etHariKerja;
    // Output
    private TextView tvTunjanganMakan, tvTunjanganTransportasi, tvGajiKotor, tvGajiBersih;
    private Button btnHitung;

    // Objek untuk memformat mata uang (misal: Rp 100.000)
    private NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gaji_pegawai_annisa);

        // Inisialisasi komponen Input
        // NOTE: et_nik dan et_nama tidak digunakan dalam perhitungan, tapi tetap dideklarasikan jika perlu
        etGajiPokok = findViewById(R.id.et_gaji_pokok);
        etTunjanganJabatan = findViewById(R.id.et_tunjangan_jabatan);
        etHariKerja = findViewById(R.id.et_hari_kerja);

        // Inisialisasi komponen Output
        tvTunjanganMakan = findViewById(R.id.tv_tunjangan_makan);
        tvTunjanganTransportasi = findViewById(R.id.tv_tunjangan_transportasi);
        tvGajiKotor = findViewById(R.id.tv_gaji_kotor);
        tvGajiBersih = findViewById(R.id.tv_gaji_bersih);

        // Inisialisasi Tombol
        btnHitung = findViewById(R.id.btn_hitung);

        btnHitung.setOnClickListener(v -> hitungGaji());
    }

    private void hitungGaji() {
        // Ambil nilai dari input field
        String sGajiPokok = etGajiPokok.getText().toString();
        String sTunjanganJabatan = etTunjanganJabatan.getText().toString();
        String sHariKerja = etHariKerja.getText().toString();

        // Cek validasi input
        if (TextUtils.isEmpty(sGajiPokok) || TextUtils.isEmpty(sTunjanganJabatan) || TextUtils.isEmpty(sHariKerja)) {
            Toast.makeText(this, "Semua kolom input (Gaji/Tunjangan/Hari Kerja) harus diisi.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            // Konversi String ke double/int
            double gajiPokok = Double.parseDouble(sGajiPokok);
            double tunjanganJabatan = Double.parseDouble(sTunjanganJabatan);
            int hariKerja = Integer.parseInt(sHariKerja);

            // 1. Hitung Tunjangan Makan dan Transportasi
            double tunjanganMakanPerHari = 20000;
            double tunjanganTransportasiPerHari = 15000;

            double tunjanganMakanTotal = tunjanganMakanPerHari * hariKerja;
            double tunjanganTransportasiTotal = tunjanganTransportasiPerHari * hariKerja;

            // 2. Hitung Gaji Kotor
            double gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakanTotal + tunjanganTransportasiTotal;

            // 3. Hitung Gaji Bersih (Asumsi Gaji Bersih = Gaji Kotor tanpa Potongan/Pajak)
            double gajiBersih = gajiKotor;

            // 4. Tampilkan Hasil
            tvTunjanganMakan.setText(formatRupiah.format(tunjanganMakanTotal));
            tvTunjanganTransportasi.setText(formatRupiah.format(tunjanganTransportasiTotal));
            tvGajiKotor.setText(formatRupiah.format(gajiKotor));
            tvGajiBersih.setText(formatRupiah.format(gajiBersih));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Pastikan nilai Gaji dan Tunjangan adalah angka yang valid.", Toast.LENGTH_LONG).show();
        }
    }
}