package com.example.lab05_01;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lab05_01_UI01 extends AppCompatActivity {

    private TextView Tv_ThongTinUser;
    private Button Bt_QuayLai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab0501_ui01);

        Tv_ThongTinUser = findViewById(R.id.Tv_ThongTinUser);
        Bt_QuayLai = findViewById(R.id.Bt_QuayLai);

        int idUser = getIntent().getIntExtra("ID_USER", -1);
        String tenDN = getIntent().getStringExtra("TEN_DN");

        Tv_ThongTinUser.setText("ID tài khoản: " + idUser + "\nTên đăng nhập: " + tenDN + "\nQuyền: User thông thường");

        Bt_QuayLai.setOnClickListener(v -> finish());

    }
}