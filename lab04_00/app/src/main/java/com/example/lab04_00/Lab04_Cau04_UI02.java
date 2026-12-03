package com.example.lab04_00;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Lab04_Cau04_UI02 extends AppCompatActivity {

    private EditText Edt_MaLop, Edt_TenLop, Edt_SiSo;
    private ListView Lv_DanhSachLop;
    private DatabaseHelper dbHelper;
    private SimpleCursorAdapter adapter;
    private long selectedRowId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau04_ui02);

        Edt_MaLop = findViewById(R.id.Edt_MaLop);
        Edt_TenLop = findViewById(R.id.Edt_TenLop);
        Edt_SiSo = findViewById(R.id.Edt_SiSo);
        Lv_DanhSachLop = findViewById(R.id.Lv_DanhSachLop);

        dbHelper = new DatabaseHelper(this);
        loadData();

        Button Bt_ThemLop = findViewById(R.id.Bt_ThemLop);
        Bt_ThemLop.setOnClickListener(v -> {
            String code = Edt_MaLop.getText().toString().trim();
            String name = Edt_TenLop.getText().toString().trim();
            String countStr = Edt_SiSo.getText().toString().trim();
            if (code.isEmpty() || name.isEmpty() || countStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ Mã lớp, Tên lớp và Sĩ số", Toast.LENGTH_SHORT).show();
                return;
            }
            dbHelper.insertClass(code, name, Integer.parseInt(countStr));
            clearInput();
            loadData();
        });

        Button Bt_CapNhatLop = findViewById(R.id.Bt_CapNhatLop);
        Bt_CapNhatLop.setOnClickListener(v -> {
            String code = Edt_MaLop.getText().toString().trim();
            String name = Edt_TenLop.getText().toString().trim();
            String countStr = Edt_SiSo.getText().toString().trim();
            if (code.isEmpty() || name.isEmpty() || countStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng chọn hoặc nhập lớp cần cập nhật", Toast.LENGTH_SHORT).show();
                return;
            }
            dbHelper.updateClass(code, name, Integer.parseInt(countStr));
            clearInput();
            loadData();
        });

        Button Bt_XoaLop = findViewById(R.id.Bt_XoaLop);
        Bt_XoaLop.setOnClickListener(v -> {
            String code = Edt_MaLop.getText().toString().trim();
            if (code.isEmpty()) {
                Toast.makeText(this, "Vui lòng chọn mã lớp cần xóa", Toast.LENGTH_SHORT).show();
                return;
            }
            dbHelper.deleteClass(code);
            clearInput();
            loadData();
        });

        Lv_DanhSachLop.setOnItemClickListener((parent, view, position, id) -> {
            Cursor cursor = (Cursor) adapter.getItem(position);
            selectedRowId = cursor.getLong(cursor.getColumnIndexOrThrow("id"));
            Edt_MaLop.setText(cursor.getString(cursor.getColumnIndexOrThrow("malop")));
            Edt_TenLop.setText(cursor.getString(cursor.getColumnIndexOrThrow("tenlop")));
            Edt_SiSo.setText(cursor.getString(cursor.getColumnIndexOrThrow("siso")));
        });
    }

    private void clearInput() {
        Edt_MaLop.setText("");
        Edt_TenLop.setText("");
        Edt_SiSo.setText("");
        selectedRowId = -1;
    }

    private void loadData() {
        Cursor cursor = dbHelper.getAllClasses();
        adapter = new SimpleCursorAdapter(
                this,
                R.layout.class_list_item,
                cursor,
                new String[]{"malop", "tenlop", "siso"},
                new int[]{R.id.Tv_MaLopItem, R.id.Tv_TenLopItem, R.id.Tv_SiSoItem},
                0
        );
        Lv_DanhSachLop.setAdapter(adapter);
    }
}