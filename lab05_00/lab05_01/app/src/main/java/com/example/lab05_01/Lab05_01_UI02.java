package com.example.lab05_01;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Lab05_01_UI02 extends AppCompatActivity {

    private TextView Tv_ThongTinAdmin;
    private ListView Lv_DanhSachUser;
    private Button Bt_QuayLai;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab0501_ui02);

        Tv_ThongTinAdmin = findViewById(R.id.Tv_ThongTinAdmin);
        Lv_DanhSachUser = findViewById(R.id.Lv_DanhSachUser);
        Bt_QuayLai = findViewById(R.id.Bt_QuayLai);

        String tenAdmin = getIntent().getStringExtra("TEN_DN");
        Tv_ThongTinAdmin.setText("Tài khoản quản trị: " + tenAdmin);

        apiService = ApiClient.getClient().create(ApiService.class);
        taiDanhSachTaiKhoan();

        Bt_QuayLai.setOnClickListener(v -> finish());
    }

    private void taiDanhSachTaiKhoan() {
        apiService.getAllUsers().enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<User> dsUser = response.body();
                    List<String> dsHienThi = new ArrayList<>();

                    for (User u : dsUser) {
                        String tenQuyen = (u.getRole() == 0) ? "Admin" : "User thường";
                        dsHienThi.add("ID: " + u.getId() + " | Tài khoản: " + u.getUsername() + " (" + tenQuyen + ")");
                    }

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            Lab05_01_UI02.this,
                            android.R.layout.simple_list_item_1,
                            dsHienThi
                    );
                    Lv_DanhSachUser.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                Toast.makeText(Lab05_01_UI02.this, "Lỗi tải danh sách: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}