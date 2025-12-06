package com.example.aplikasiinventaris;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnData = findViewById(R.id.btnData);
        Button btnInfo = findViewById(R.id.btnInfo);

        btnData.setOnClickListener(v -> startActivity(new Intent(this, ListBarangActivity.class)));
        btnInfo.setOnClickListener(v -> startActivity(new Intent(this, InfoActivity.class)));
    }
}
