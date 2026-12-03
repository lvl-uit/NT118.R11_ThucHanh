package com.example.lab05_01;

import android.content.Intent;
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

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private TextView Tv_TieuDe, Tv_ThongBao;
    private EditText Et_TenDN, Et_MatKhau;
    private Button Bt_DangNhap, Bt_DangKy;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Tv_TieuDe = findViewById(R.id.Tv_TieuDe);
        Tv_ThongBao = findViewById(R.id.Tv_ThongBao);
        Et_TenDN = findViewById(R.id.Et_TenDN);
        Et_MatKhau = findViewById(R.id.Et_MatKhau);
        Bt_DangNhap = findViewById(R.id.Bt_DangNhap);
        Bt_DangKy = findViewById(R.id.Bt_DangKy);

        apiService = ApiClient.getClient().create(ApiService.class);

        Bt_DangNhap.setOnClickListener(v -> xuLyDangNhap());

        Bt_DangKy.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Lab05_01_UI03.class);
            startActivity(intent);
        });
    }

    private String maHoaMD5(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xFF & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    private void xuLyDangNhap() {
        String tenDN = Et_TenDN.getText().toString().trim();
        String matKhau = Et_MatKhau.getText().toString().trim();

        if (tenDN.isEmpty() || matKhau.isEmpty()) {
            Tv_ThongBao.setText("Vui lòng nhập đầy đủ Tên ĐN và Mật khẩu!");
            return;
        }

        String matKhauMD5 = maHoaMD5(matKhau);
        User userRequest = new User(tenDN, matKhauMD5);

        apiService.checkLogin(userRequest).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse kq = response.body();
                    if ("success".equals(kq.getStatus())) {
                        Tv_ThongBao.setText("");
                        Toast.makeText(MainActivity.this, kq.getMessage(), Toast.LENGTH_SHORT).show();

                        Intent intent;
                        if (kq.getRole() == 0) {
                            intent = new Intent(MainActivity.this, Lab05_01_UI02.class);
                        } else {
                            intent = new Intent(MainActivity.this, Lab05_01_UI01.class);
                        }

                        intent.putExtra("ID_USER", kq.getId());
                        intent.putExtra("TEN_DN", kq.getUsername());
                        startActivity(intent);
                    } else {
                        Tv_ThongBao.setText(kq.getMessage());
                    }
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Tv_ThongBao.setText("Lỗi kết nối Server: " + t.getMessage());
            }
        });
    }
}