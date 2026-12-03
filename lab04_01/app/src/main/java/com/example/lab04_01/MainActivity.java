package com.example.lab04_01;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button Bt_Vidu, Bt_Cau01, Bt_Cau02, Bt_Cau03, Bt_Cau04, Bt_Cau05, Bt_Cau06;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Bt_Vidu  = findViewById(R.id.Bt_Vidu);
        Bt_Cau01 = findViewById(R.id.Bt_Cau01);
        Bt_Cau02 = findViewById(R.id.Bt_Cau02);
        Bt_Cau03 = findViewById(R.id.Bt_Cau03);
        Bt_Cau04 = findViewById(R.id.Bt_Cau04);
        Bt_Cau05 = findViewById(R.id.Bt_Cau05);
        Bt_Cau06 = findViewById(R.id.Bt_Cau06);

        Bt_Vidu.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab04_Vidu_UI01.class)));
        Bt_Cau01.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab04_Cau01_UI01.class)));
        Bt_Cau02.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab04_Cau02_UI01.class)));
        Bt_Cau03.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab04_Cau03_UI01.class)));
        Bt_Cau04.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab04_Cau04_UI01.class)));
        Bt_Cau05.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab04_Cau05_UI01.class)));
        Bt_Cau06.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Lab04_Cau06_UI01.class)));
    }
}