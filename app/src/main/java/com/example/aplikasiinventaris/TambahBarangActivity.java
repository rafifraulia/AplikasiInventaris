package com.example.aplikasiinventaris;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class TambahBarangActivity extends AppCompatActivity {
    EditText etNama, etJumlah, etHarga, etLokasi;
    Button btnSimpan;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_barang);

        db = new DatabaseHelper(this);
        etNama = findViewById(R.id.etNama);
        etJumlah = findViewById(R.id.etJumlah);
        etHarga = findViewById(R.id.etHarga);
        etLokasi = findViewById(R.id.etLokasi);
        btnSimpan = findViewById(R.id.btnSimpan);

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String sJumlah = etJumlah.getText().toString().trim();
            String sHarga = etHarga.getText().toString().trim();
            String lokasi = etLokasi.getText().toString().trim();

            if (nama.isEmpty() || sJumlah.isEmpty() || sHarga.isEmpty()) {
                Toast.makeText(this, "Lengkapi data!", Toast.LENGTH_SHORT).show();
                return;
            }
            int jumlah = Integer.parseInt(sJumlah);
            double harga = Double.parseDouble(sHarga);

            long id = db.insertBarang(nama, jumlah, harga, lokasi);
            if (id > 0) {
                Toast.makeText(this, "Tersimpan", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal simpan", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
