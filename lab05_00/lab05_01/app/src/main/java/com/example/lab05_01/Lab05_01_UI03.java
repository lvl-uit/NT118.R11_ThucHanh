package com.example.lab05_01;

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

public class Lab05_01_UI03 extends AppCompatActivity {

    private EditText Et_TenDN_DK, Et_MatKhau_DK, Et_NhapLaiMK;
    private Button Bt_XacNhanDK, Bt_QuayLai;
    private TextView Tv_ThongBaoDK;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab0501_ui03);

        Et_TenDN_DK = findViewById(R.id.Et_TenDN_DK);
        Et_MatKhau_DK = findViewById(R.id.Et_MatKhau_DK);
        Et_NhapLaiMK = findViewById(R.id.Et_NhapLaiMK);
        Bt_XacNhanDK = findViewById(R.id.Bt_XacNhanDK);
        Bt_QuayLai = findViewById(R.id.Bt_QuayLai);
        Tv_ThongBaoDK = findViewById(R.id.Tv_ThongBaoDK);

        apiService = ApiClient.getClient().create(ApiService.class);

        Bt_XacNhanDK.setOnClickListener(v -> xuLyDangKy());
        Bt_QuayLai.setOnClickListener(v -> finish());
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

    private void xuLyDangKy() {
        String tenDN = Et_TenDN_DK.getText().toString().trim();
        String matKhau = Et_MatKhau_DK.getText().toString().trim();
        String nhapLaiMK = Et_NhapLaiMK.getText().toString().trim();

        if (tenDN.isEmpty() || matKhau.isEmpty() || nhapLaiMK.isEmpty()) {
            Tv_ThongBaoDK.setText("Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        if (!matKhau.equals(nhapLaiMK)) {
            Tv_ThongBaoDK.setText("Mật khẩu nhập lại không khớp!");
            return;
        }

        String matKhauMD5 = maHoaMD5(matKhau);
        User newUser = new User(tenDN, matKhauMD5);

        apiService.registerUser(newUser).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse kq = response.body();
                    if ("success".equals(kq.getStatus())) {
                        Toast.makeText(Lab05_01_UI03.this, kq.getMessage(), Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Tv_ThongBaoDK.setText(kq.getMessage());
                    }
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Tv_ThongBaoDK.setText("Lỗi kết nối Server: " + t.getMessage());
            }
        });
    }
}