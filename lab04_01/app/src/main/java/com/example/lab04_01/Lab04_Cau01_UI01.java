package com.example.lab04_01;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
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

        sharedPref = getSharedPreferences("Cau01_save", MODE_PRIVATE);

        Bt_Luu.setOnClickListener(view -> {
            String name = Edt_HoTen.getText().toString().trim();
            String ageStr = Edt_Tuoi.getText().toString().trim();
            String place = Edt_QueQuan.getText().toString().trim();

            if (name.isEmpty()) {
                Edt_HoTen.setError("Họ và tên không được để trống!");
                Edt_HoTen.requestFocus();
                return;
            }

            if (ageStr.isEmpty()) {
                Edt_Tuoi.setError("Tuổi không được để trống!");
                Edt_Tuoi.requestFocus();
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageStr);
                if (age < 0) {
                    Edt_Tuoi.setError("Vui lòng nhận số tuổi hợp lệ!");
                    Edt_Tuoi.requestFocus();
                    return;
                }
            } catch (NumberFormatException e) {
                Edt_Tuoi.setError("Vui lòng nhận số tuổi hợp lệ!");
                Edt_Tuoi.requestFocus();
                return;
            }

            if (place.isEmpty()) {
                Edt_QueQuan.setError("Quê quán không được để trống!");
                Edt_QueQuan.requestFocus();
                return;
            }

            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putString("name", name);
            editor.putString("age", String.valueOf(age));
            editor.putString("place", place);
            editor.apply();

            Toast.makeText(this, "Đã lưu thành công!", Toast.LENGTH_SHORT).show();
        });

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