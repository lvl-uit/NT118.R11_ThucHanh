package com.example.lab04_01;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class Lab04_Cau06_UI03 extends AppCompatActivity {

    private TextView Tv_Username;
    private Button Bt_DangXuat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau06_ui03);

        Tv_Username = findViewById(R.id.Tv_Username);
        Bt_DangXuat = findViewById(R.id.Bt_DangXuat);

        String username = getIntent().getStringExtra("USERNAME_KEY");
        if (username != null && !username.isEmpty()) {
            Tv_Username.setText("Username: " + username);
        }

        Bt_DangXuat.setOnClickListener(v -> {
            SharedPreferences sharedPref = getSharedPreferences("Cau06_LoginPref", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.clear();
            editor.apply();

            Toast.makeText(this, "Đã đăng xuất!", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(Lab04_Cau06_UI03.this, Lab04_Cau06_UI01.class);
            startActivity(intent);
            finish();
        });
    }
}