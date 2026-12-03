package com.example.lab02_00;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnCau1).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab2_Cau01.class)));

        findViewById(R.id.btnCau2).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab2_Cau02.class)));

        findViewById(R.id.btnCau3).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab2_Cau03.class)));

        findViewById(R.id.btnCau4).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab2_Cau04.class)));
    }
}