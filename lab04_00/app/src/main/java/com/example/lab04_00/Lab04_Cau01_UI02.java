package com.example.lab04_00;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lab04_Cau01_UI02 extends AppCompatActivity {

    private LinearLayout Layout_MainSetting;
    private Button Bt_StartMySetting;
    private SharedPreferences sharedPref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau01_ui02);

        // Ánh xạ các thành phần giao diện
        Layout_MainSetting = findViewById(R.id.Layout_MainSetting);
        Bt_StartMySetting = findViewById(R.id.Bt_StartMySetting);

        // Khởi tạo SharedPreferences (phải cùng tên "MySettingPrefs" với file UI03)
        sharedPref = getSharedPreferences("MySettingPrefs", MODE_PRIVATE);

        // Xử lý sự kiện nhấn nút: Mở màn hình Setting (Lab04_Cau01_UI03)
        Bt_StartMySetting.setOnClickListener(v -> {
            Intent intent = new Intent(Lab04_Cau01_UI02.this, Lab04_Cau01_UI03.class);
            startActivity(intent);
        });
    }

    // Hàm onResume() tự động chạy mỗi khi quay lại màn hình này từ UI03
    @Override
    protected void onResume() {
        super.onResume();

        // Kiểm tra xem người dùng đã từng thao tác lưu cài đặt bên UI03 chưa
        boolean hasOpened = sharedPref.getBoolean("has_opened", false);

        if (hasOpened) {
            // 1. Đọc trạng thái của tùy chọn Checkbox 1 và hiển thị thông báo Toast
            boolean isChecked = sharedPref.getBoolean("checkbox_pref", false);
            Toast.makeText(this, "checked=" + isChecked, Toast.LENGTH_SHORT).show();

            // 2. Đọc tùy chọn màu nền và thay đổi màu nền của Layout chính
            boolean isRed = sharedPref.getBoolean("bg_color_pref", false);
            if (isRed) {
                // Nếu checked -> Tô màu Đỏ
                Layout_MainSetting.setBackgroundColor(Color.RED);
            } else {
                // Nếu unchecked -> Tô màu Xanh (Xanh cyan giống hình minh họa)
                Layout_MainSetting.setBackgroundColor(Color.parseColor("#0091EA"));
            }
        }
    }
}