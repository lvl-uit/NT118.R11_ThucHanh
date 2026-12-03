package com.example.lab04_01;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Lab04_Vidu_UI01 extends AppCompatActivity {

    private EditText Edt_NhapA, Edt_NhapB, Edt_KetQua;
    private Button Bt_Tong, Bt_Clear, Bt_QuayLaiMain;
    private TextView Tv_LichSu;
    private String lichsu = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_vidu_ui01);

        Edt_NhapA = findViewById(R.id.Edt_NhapA);
        Edt_NhapB = findViewById(R.id.Edt_NhapB);
        Edt_KetQua = findViewById(R.id.Edt_KetQua);
        Bt_Tong = findViewById(R.id.Bt_Tong);
        Bt_Clear = findViewById(R.id.Bt_Clear);
        Bt_QuayLaiMain = findViewById(R.id.Bt_QuayLaiMain);
        Tv_LichSu = findViewById(R.id.Tv_LichSu);

        SharedPreferences mypref = getSharedPreferences("vidu_save", MODE_PRIVATE);
        lichsu = mypref.getString("ls", "");
        Tv_LichSu.setText(lichsu);

        Bt_Tong.setOnClickListener(v -> {
            String strA = Edt_NhapA.getText().toString().trim();
            String strB = Edt_NhapB.getText().toString().trim();

            if (strA.isEmpty() || strB.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ số A và B", Toast.LENGTH_SHORT).show();
                return;
            }

            int a = Integer.parseInt(strA);
            int b = Integer.parseInt(strB);
            int kq = a + b;

            Edt_KetQua.setText(String.valueOf(kq));
            lichsu += a + " + " + b + " = " + kq + "\n";
            Tv_LichSu.setText(lichsu);
        });

        Bt_Clear.setOnClickListener(v -> {
            lichsu = "";
            Tv_LichSu.setText(lichsu);
            Edt_NhapA.setText("");
            Edt_NhapB.setText("");
            Edt_KetQua.setText("");
        });

        Bt_QuayLaiMain.setOnClickListener(v -> finish());

    }

    @Override
    protected void onPause() {
        super.onPause();
        SharedPreferences mypref = getSharedPreferences("vidu_save", MODE_PRIVATE);
        SharedPreferences.Editor myedit = mypref.edit();
        myedit.putString("ls", lichsu);
        myedit.commit();
    }

}