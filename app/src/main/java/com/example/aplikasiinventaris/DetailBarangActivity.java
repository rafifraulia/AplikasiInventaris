package com.example.aplikasiinventaris;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DetailBarangActivity extends AppCompatActivity {
    DatabaseHelper db;
    TextView tvNama, tvJumlah, tvHarga, tvLokasi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_barang);

        db = new DatabaseHelper(this);
        tvNama = findViewById(R.id.tvNama);
        tvJumlah = findViewById(R.id.tvJumlah);
        tvHarga = findViewById(R.id.tvHarga);
        tvLokasi = findViewById(R.id.tvLokasi);

        int id = getIntent().getIntExtra("id", -1);
        Barang b = db.getBarangById(id);
        if (b != null) {
            tvNama.setText(b.getNama());
            tvJumlah.setText(String.valueOf(b.getJumlah()));
            tvHarga.setText(String.valueOf(b.getHarga()));
            tvLokasi.setText(b.getLokasi());
        }
    }
}
