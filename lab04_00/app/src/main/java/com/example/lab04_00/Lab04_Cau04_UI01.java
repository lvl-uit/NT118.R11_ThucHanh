package com.example.lab04_00;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Lab04_Cau04_UI01 extends AppCompatActivity {

    private EditText Edt_TaiKhoan, Edt_MatKhau;
    private Button Bt_DangNhap, Bt_DangKy, Bt_MoQuanLyLop;
    private TextView Tv_ChuoiMD5;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau04_ui01);

        Edt_TaiKhoan = findViewById(R.id.Edt_TaiKhoan);
        Edt_MatKhau = findViewById(R.id.Edt_MatKhau);
        Bt_DangNhap = findViewById(R.id.Bt_DangNhap);
        Bt_DangKy = findViewById(R.id.Bt_DangKy);
        Bt_MoQuanLyLop = findViewById(R.id.Bt_MoQuanLyLop);
        Tv_ChuoiMD5 = findViewById(R.id.Tv_ChuoiMD5);

        dbHelper = new DatabaseHelper(this);

        // Xử lý nút ĐĂNG KÝ người dùng mới vào bảng Users
        Bt_DangKy.setOnClickListener(v -> {
            String user = Edt_TaiKhoan.getText().toString().trim();
            String pass = Edt_MatKhau.getText().toString().trim();
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ username và password!", Toast.LENGTH_SHORT).show();
                return;
            }
            String md5Pass = DatabaseHelper.md5(pass);
            boolean success = dbHelper.registerUser(user, pass);
            if (success) {
                Tv_ChuoiMD5.setText("Đăng ký thành công!\nUsername: " + user + "\nPassword (MD5): " + md5Pass);
                Toast.makeText(this, "Đăng ký tài khoản thành công!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Tên đăng nhập đã tồn tại!", Toast.LENGTH_SHORT).show();
            }
        });

        // Xử lý nút ĐĂNG NHẬP kiểm tra từ bảng Users trong SQLite
        Bt_DangNhap.setOnClickListener(v -> {
            String user = Edt_TaiKhoan.getText().toString().trim();
            String pass = Edt_MatKhau.getText().toString().trim();
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ username và password!", Toast.LENGTH_SHORT).show();
                return;
            }
            String md5Pass = DatabaseHelper.md5(pass);
            Tv_ChuoiMD5.setText("Đang kiểm tra với MD5: " + md5Pass);

            if (dbHelper.checkUserLogin(user, pass)) {
                Toast.makeText(this, "Đăng nhập thành công! Chuyển sang Quản Lý Lớp Học...", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Lab04_Cau04_UI01.this, Lab04_Cau04_UI02.class));
            } else {
                Toast.makeText(this, "Sai tên đăng nhập hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
            }
        });

        // Nút mở nhanh màn hình Quản Lý Lớp Học
        Bt_MoQuanLyLop.setOnClickListener(v -> {
            startActivity(new Intent(Lab04_Cau04_UI01.this, Lab04_Cau04_UI02.class));
        });
    }
}