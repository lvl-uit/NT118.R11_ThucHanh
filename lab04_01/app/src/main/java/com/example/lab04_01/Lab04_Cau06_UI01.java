package com.example.lab04_01;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Lab04_Cau06_UI01 extends AppCompatActivity {

    private EditText Edt_TaiKhoan, Edt_MatKhau;
    private CheckBox Cb_NhoDangNhap;
    private Button Bt_XacNhan, Bt_ChuyenDangKy;
    private DatabaseHelper dbHelper;
    private SharedPreferences sharedPref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau06_ui01);

        dbHelper = new DatabaseHelper(this);
        sharedPref = getSharedPreferences("Cau06_LoginPref", MODE_PRIVATE);

        boolean isRemember = sharedPref.getBoolean("remember", false);
        if (isRemember) {
            String savedUser = sharedPref.getString("user", "");
            if (!savedUser.isEmpty()) {
                Intent intent = new Intent(Lab04_Cau06_UI01.this, Lab04_Cau06_UI03.class);
                intent.putExtra("USERNAME_KEY", savedUser);
                startActivity(intent);
                finish();
                return;
            }
        }

        Edt_TaiKhoan = findViewById(R.id.Edt_TaiKhoan);
        Edt_MatKhau = findViewById(R.id.Edt_MatKhau);
        Cb_NhoDangNhap = findViewById(R.id.Cb_NhoDangNhap);
        Bt_XacNhan = findViewById(R.id.Bt_XacNhan);
        Bt_ChuyenDangKy = findViewById(R.id.Bt_ChuyenDangKy);

        Bt_ChuyenDangKy.setOnClickListener(v -> {
            Intent intent = new Intent(Lab04_Cau06_UI01.this, Lab04_Cau06_UI02.class);
            startActivity(intent);
        });

        Bt_XacNhan.setOnClickListener(v -> {
            String username = Edt_TaiKhoan.getText().toString().trim();
            String password = Edt_MatKhau.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ Tên đăng nhập và Mật khẩu!", Toast.LENGTH_SHORT).show();
                return;
            }

            String encryptedPass = md5(password);

            boolean isValid = dbHelper.checkUserLogin(username, encryptedPass);
            if (isValid) {
                Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();

                SharedPreferences.Editor editor = sharedPref.edit();
                if (Cb_NhoDangNhap.isChecked()) {
                    editor.putString("user", username);

                    editor.putString("pass", encryptedPass);

                    editor.putBoolean("remember", true);
                } else {
                    editor.clear();
                }
                editor.apply();

                Intent intent = new Intent(Lab04_Cau06_UI01.this, Lab04_Cau06_UI03.class);
                intent.putExtra("USERNAME_KEY", username);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Sai tên đăng nhập hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public static String md5(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            digest.update(input.getBytes());
            byte[] messageDigest = digest.digest();

            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String h = Integer.toHexString(0xFF & b);
                while (h.length() < 2) {
                    h = "0" + h;
                }
                hexString.append(h);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }
}