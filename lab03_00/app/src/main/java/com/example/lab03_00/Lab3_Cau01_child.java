package com.example.lab03_00;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lab3_Cau01_child extends AppCompatActivity {

    TextView tvThongTinHienThi;
    Button btnDong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab3_cau01_child);

        tvThongTinHienThi = findViewById(R.id.textView_ThongTinHienThi);
        btnDong = findViewById(R.id.btn_Dong);

        Intent myintent = getIntent();

        Bundle mybundle = myintent.getBundleExtra("mypackage");

        if (mybundle != null) {
            String result = mybundle.getString("thongtin");
            tvThongTinHienThi.setText(result);
        }

        btnDong.setOnClickListener(v -> finish());

    }
}