package com.example.aplikasiinventaris;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.Toast;

import java.util.List;

public class ListBarangActivity extends AppCompatActivity implements BarangAdapter.OnItemClick {
    RecyclerView rv;
    BarangAdapter adapter;
    DatabaseHelper db;
    Button btnTambah;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_barang);

        db = new DatabaseHelper(this);
        rv = findViewById(R.id.recyclerBarang);
        btnTambah = findViewById(R.id.btnTambah);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BarangAdapter(this);
        adapter.setOnItemClick(this);
        rv.setAdapter(adapter);

        btnTambah.setOnClickListener(v ->
                startActivity(new Intent(this, TambahBarangActivity.class)));

        loadData();
    }

    private void loadData() {
        List<Barang> data = db.getAllBarang();
        adapter.submit(data);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    @Override
    public void onClick(Barang b) {
        String[] opsi = {"Lihat Data", "Update Data", "Hapus Data"};
        new AlertDialog.Builder(this)
                .setTitle(b.getNama())
                .setItems(opsi, (d, which) -> {
                    if (which == 0) { // detail
                        Intent i = new Intent(this, DetailBarangActivity.class);
                        i.putExtra("id", b.getId());
                        startActivity(i);
                    } else if (which == 1) { // edit
                        Intent i = new Intent(this, EditBarangActivity.class);
                        i.putExtra("id", b.getId());
                        startActivity(i);
                    } else { // hapus
                        int rows = db.deleteBarang(b.getId());
                        if (rows > 0) Toast.makeText(this, "Data terhapus", Toast.LENGTH_SHORT).show();
                        loadData();
                    }
                }).show();
    }
}
