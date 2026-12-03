package com.example.lab04_00;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lab04_Cau01_UI03 extends AppCompatActivity {

    private CheckBox Cb_Pref1, Cb_Pref2;
    private Button Bt_DongY;
    private SharedPreferences sharedPref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau01_ui03);

        Cb_Pref1 = findViewById(R.id.Cb_Pref1);
        Cb_Pref2 = findViewById(R.id.Cb_Pref2);
        Bt_DongY = findViewById(R.id.Bt_DongY);

        sharedPref = getSharedPreferences("MySettingPrefs", MODE_PRIVATE);

        // Đọc lại trạng thái đã lưu trước đó để hiển thị lên CheckBox
        Cb_Pref1.setChecked(sharedPref.getBoolean("checkbox_pref", false));
        Cb_Pref2.setChecked(sharedPref.getBoolean("bg_color_pref", false));

        // Khi người dùng bấm tick vào ô 1: lưu trạng thái ngay lập tức
        Cb_Pref1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putBoolean("checkbox_pref", isChecked);
            editor.putBoolean("has_opened", true);
            editor.apply();
        });

        // Khi người dùng bấm tick vào ô 2 (Cấu hình màu nền): lưu trạng thái ngay lập tức
        Cb_Pref2.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putBoolean("bg_color_pref", isChecked);
            editor.putBoolean("has_opened", true);
            editor.apply();
        });

        // Bấm nút quay về màn hình chính
        Bt_DongY.setOnClickListener(v -> finish());

    }
}