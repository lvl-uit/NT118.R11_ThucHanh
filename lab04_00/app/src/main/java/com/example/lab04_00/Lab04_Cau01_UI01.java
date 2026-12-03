package com.example.lab04_00;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lab04_Cau01_UI01 extends AppCompatActivity {

    private EditText Edt_HoTen, Edt_Tuoi, Edt_QueQuan;
    private Button Bt_Luu, Bt_TaiDuLieu;
    private TextView Tv_KetQua;
    private SharedPreferences sharedPref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau01_ui01);

        Edt_HoTen = findViewById(R.id.Edt_HoTen);
        Edt_Tuoi = findViewById(R.id.Edt_Tuoi);
        Edt_QueQuan = findViewById(R.id.Edt_QueQuan);
        Bt_Luu = findViewById(R.id.Bt_Luu);
        Bt_TaiDuLieu = findViewById(R.id.Bt_TaiDuLieu);
        Tv_KetQua = findViewById(R.id.Tv_KetQua);

        // Khởi tạo SharedPreferences tên "MyPrefs"
        sharedPref = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        // Lưu dữ liệu vào SharedPreferences
        Bt_Luu.setOnClickListener(view -> {
            String name = Edt_HoTen.getText().toString();
            String age = Edt_Tuoi.getText().toString();
            String place = Edt_QueQuan.getText().toString();

            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putString("name", name);
            editor.putString("age", age);
            editor.putString("place", place);
            editor.apply();
            Toast.makeText(this, "Đã lưu thành công!", Toast.LENGTH_SHORT).show();
        });

        // Đọc dữ liệu từ SharedPreferences
        Bt_TaiDuLieu.setOnClickListener(view -> {
            String name = sharedPref.getString("name", "Không có dữ liệu");
            String age = sharedPref.getString("age", "Không có dữ liệu");
            String place = sharedPref.getString("place", "Không có dữ liệu");

            String result = "Họ và tên: " + name + "\n" +
                    "Tuổi: " + age + "\n" +
                    "Quê quán: " + place;
            Tv_KetQua.setText(result);
        });
    }
}