package com.example.lab04_01;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Lab04_Cau06_UI02 extends AppCompatActivity {

    private EditText Edt_Reg_TaiKhoan, Edt_Reg_MatKhau, Edt_Reg_NhapLaiMatKhau;
    private Button Bt_Reg_DangKy, Bt_Reg_QuayLai;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau06_ui02);

        Edt_Reg_TaiKhoan = findViewById(R.id.Edt_Reg_TaiKhoan);
        Edt_Reg_MatKhau = findViewById(R.id.Edt_Reg_MatKhau);
        Edt_Reg_NhapLaiMatKhau = findViewById(R.id.Edt_Reg_NhapLaiMatKhau);
        Bt_Reg_DangKy = findViewById(R.id.Bt_Reg_DangKy);
        Bt_Reg_QuayLai = findViewById(R.id.Bt_Reg_QuayLai);

        dbHelper = new DatabaseHelper(this);

        Bt_Reg_DangKy.setOnClickListener(v -> {
            String username = Edt_Reg_TaiKhoan.getText().toString().trim();
            String password = Edt_Reg_MatKhau.getText().toString().trim();
            String confirmPass = Edt_Reg_NhapLaiMatKhau.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPass)) {
                Toast.makeText(this, "Mật khẩu nhập lại không khớp!", Toast.LENGTH_SHORT).show();
                return;
            }

            String encryptedPass = Lab04_Cau06_UI01.md5(password);
            boolean isInserted = dbHelper.registerUser(username, encryptedPass);

            if (isInserted) {
                Toast.makeText(this, "Đăng ký tài khoản thành công!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Tên đăng nhập đã tồn tại!", Toast.LENGTH_SHORT).show();
            }
        });

        Bt_Reg_QuayLai.setOnClickListener(v -> finish());
    }
}