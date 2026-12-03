package com.example.lab04_01;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lab04_Cau02_UI01 extends AppCompatActivity {

    private LinearLayout Layout_MainSetting;
    private Button Bt_StartMySetting;
    private SharedPreferences sharedPref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau02_ui01);

        Layout_MainSetting = findViewById(R.id.Layout_MainSetting);
        Bt_StartMySetting = findViewById(R.id.Bt_StartMySetting);

        sharedPref = getSharedPreferences("Cau02_save", MODE_PRIVATE);

        Bt_StartMySetting.setOnClickListener(v -> {
            Intent intent = new Intent(Lab04_Cau02_UI01.this, Lab04_Cau02_UI02.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        boolean hasOpened = sharedPref.getBoolean("has_opened", false);

        if (hasOpened) {
            boolean isChecked = sharedPref.getBoolean("checkbox_pref", false);
            Toast.makeText(this, "checked=" + isChecked, Toast.LENGTH_SHORT).show();

            boolean isRed = sharedPref.getBoolean("bg_color_pref", false);
            if (isRed) {
                Layout_MainSetting.setBackgroundColor(Color.RED);
            } else {
                Layout_MainSetting.setBackgroundColor(Color.parseColor("#0091EA"));
            }
        }
    }
}