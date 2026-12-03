package com.example.lab03_00;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btn_Cau01, btn_Cau02;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn_Cau01 = findViewById(R.id.btn_Cau01);
        btn_Cau02 = findViewById(R.id.btn_Cau02);

        findViewById(R.id.btn_Cau01).setOnClickListener(view -> startActivity(new Intent(MainActivity.this, Lab3_Cau01_main.class)));
        findViewById(R.id.btn_Cau02).setOnClickListener(view -> startActivity(new Intent(MainActivity.this, Lab3_Cau02_main.class)));

    }
}