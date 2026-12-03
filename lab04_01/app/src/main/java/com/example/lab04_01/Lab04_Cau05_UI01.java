package com.example.lab04_01;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.database.Cursor;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;

public class Lab04_Cau05_UI01 extends AppCompatActivity {

    private EditText Edt_MaLop, Edt_TenLop, Edt_SiSo;
    private Button Bt_Them;
    private ListView Lv_DanhSachLop;
    private DatabaseHelper dbHelper;
    private SimpleCursorAdapter adapter;
    private long selectedRowId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau05_ui01);

        Edt_MaLop = findViewById(R.id.Edt_MaLop);
        Edt_TenLop = findViewById(R.id.Edt_TenLop);
        Edt_SiSo = findViewById(R.id.Edt_SiSo);
        Lv_DanhSachLop = findViewById(R.id.Lv_DanhSachLop);

        Bt_Them = findViewById(R.id.Bt_Them);
        Button Bt_CapNhat = findViewById(R.id.Bt_CapNhat);
        Button Bt_Xoa = findViewById(R.id.Bt_Xoa);

        dbHelper = new DatabaseHelper(this);
        loadData();

        Bt_Them.setOnClickListener(v -> {
            String code = Edt_MaLop.getText().toString().trim();
            String name = Edt_TenLop.getText().toString().trim();
            String countStr = Edt_SiSo.getText().toString().trim();

            if (code.isEmpty() || name.isEmpty() || countStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ Mã lớp, Tên lớp, Sĩ số!", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.insertClass(code, name, Integer.parseInt(countStr));
            Toast.makeText(this, "Đã gửi yêu cầu thêm lớp học!", Toast.LENGTH_SHORT).show();
            clearInput();
            loadData();
        });

        Bt_CapNhat.setOnClickListener(v -> {
            String code = Edt_MaLop.getText().toString().trim();
            String name = Edt_TenLop.getText().toString().trim();
            String countStr = Edt_SiSo.getText().toString().trim();

            if (code.isEmpty() || name.isEmpty() || countStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng chọn lớp học và nhập đủ thông tin cần sửa!", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.updateClass(code, name, Integer.parseInt(countStr));
            Toast.makeText(this, "Đã cập nhật thông tin lớp!", Toast.LENGTH_SHORT).show();
            clearInput();
            loadData();
        });

        Bt_Xoa.setOnClickListener(v -> {
            String code = Edt_MaLop.getText().toString().trim();
            if (code.isEmpty()) {
                Toast.makeText(this, "Vui lòng chọn lớp học cần xóa!", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.deleteClass(code);
            Toast.makeText(this, "Đã xóa lớp học!", Toast.LENGTH_SHORT).show();
            clearInput();
            loadData();
        });

        Lv_DanhSachLop.setOnItemClickListener((parent, view, position, id) -> {
            Cursor cursor = (Cursor) adapter.getItem(position);
            if (cursor != null) {
                selectedRowId = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
                Edt_MaLop.setText(cursor.getString(cursor.getColumnIndexOrThrow("malop")));
                Edt_TenLop.setText(cursor.getString(cursor.getColumnIndexOrThrow("tenlop")));
                Edt_SiSo.setText(cursor.getString(cursor.getColumnIndexOrThrow("siso")));

                Bt_Them.setEnabled(false);
                Edt_MaLop.setEnabled(false);
            }
        });
    }

    private void clearInput() {
        Edt_MaLop.setText("");
        Edt_TenLop.setText("");
        Edt_SiSo.setText("");
        selectedRowId = -1;

        Bt_Them.setEnabled(true);
        Edt_MaLop.setEnabled(true);
    }

    private void loadData() {
        Cursor cursor = dbHelper.getAllClasses();
        adapter = new SimpleCursorAdapter(
                this,
                R.layout.activity_lab04_cau05_ui02,
                cursor,
                new String[]{"malop", "tenlop", "siso"},
                new int[]{R.id.Tv_MaLop, R.id.Tv_TenLop, R.id.Tv_SiSo},
                0
        );
        Lv_DanhSachLop.setAdapter(adapter);
    }
}