package com.example.aplikasiinventaris;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EditBarangActivity extends AppCompatActivity {
    EditText etNama, etJumlah, etHarga, etLokasi;
    Button btnUpdate;
    DatabaseHelper db;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_barang);

        db = new DatabaseHelper(this);
        etNama = findViewById(R.id.etNama);
        etJumlah = findViewById(R.id.etJumlah);
        etHarga = findViewById(R.id.etHarga);
        etLokasi = findViewById(R.id.etLokasi);
        btnUpdate = findViewById(R.id.btnUpdate);

        id = getIntent().getIntExtra("id", -1);
        Barang b = db.getBarangById(id);
        if (b != null) {
            etNama.setText(b.getNama());
            etJumlah.setText(String.valueOf(b.getJumlah()));
            etHarga.setText(String.valueOf(b.getHarga()));
            etLokasi.setText(b.getLokasi());
        }

        btnUpdate.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String sJumlah = etJumlah.getText().toString().trim();
            String sHarga = etHarga.getText().toString().trim();
            String lokasi = etLokasi.getText().toString().trim();

            if (nama.isEmpty() || sJumlah.isEmpty() || sHarga.isEmpty()) {
                Toast.makeText(this, "Lengkapi data!", Toast.LENGTH_SHORT).show();
                return;
            }

            Barang ubah = new Barang(id, nama, Integer.parseInt(sJumlah),
                    Double.parseDouble(sHarga), lokasi);
            int rows = db.updateBarang(ubah);
            if (rows > 0) { Toast.makeText(this, "Data diupdate", Toast.LENGTH_SHORT).show(); finish(); }
            else { Toast.makeText(this, "Gagal update", Toast.LENGTH_SHORT).show(); }
        });
    }
}
