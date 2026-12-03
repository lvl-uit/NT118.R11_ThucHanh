package com.example.lab04_00;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Lab04_Cau02_UI01 extends AppCompatActivity {

    private static final String FILE_NAME = "notes.txt";
    private EditText Edt_NhapGhiChu;
    private ListView Lv_GhiChu;
    private ArrayList<String> notesList;
    private ArrayAdapter<String> adapter;

    private int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab04_cau02_ui01);

        Edt_NhapGhiChu = findViewById(R.id.Edt_NhapGhiChu);
        Button Bt_Them = findViewById(R.id.Bt_Them);
        Button Bt_CapNhat = findViewById(R.id.Bt_CapNhat);
        Lv_GhiChu = findViewById(R.id.Lv_GhiChu);

        notesList = readNotesFromFile();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notesList);
        Lv_GhiChu.setAdapter(adapter);

        // Khi chọn ghi chú từ danh sách để sửa
        Lv_GhiChu.setOnItemClickListener((parent, view, position, id) -> {
            Edt_NhapGhiChu.setText(notesList.get(position));
            selectedIndex = position;
        });

        // Thêm ghi chú mới
        Bt_Them.setOnClickListener(v -> {
            String note = Edt_NhapGhiChu.getText().toString().trim();
            if (!note.isEmpty()) {
                notesList.add(note);
                writeNotesToFile(notesList);
                adapter.notifyDataSetChanged();
                Edt_NhapGhiChu.setText("");
                selectedIndex = -1;
            }
        });

        // Cập nhật ghi chú đã chọn
        Bt_CapNhat.setOnClickListener(v -> {
            String note = Edt_NhapGhiChu.getText().toString().trim();
            if (!note.isEmpty() && selectedIndex != -1) {
                notesList.set(selectedIndex, note);
                writeNotesToFile(notesList);
                adapter.notifyDataSetChanged();
                Edt_NhapGhiChu.setText("");
                selectedIndex = -1;
            }
        });
    }

    private ArrayList<String> readNotesFromFile() {
        ArrayList<String> list = new ArrayList<>();
        try {
            FileInputStream fis = openFileInput(FILE_NAME);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(line);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    private void writeNotesToFile(ArrayList<String> list) {
        try {
            FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE);
            for (String note : list) {
                fos.write((note + "\n").getBytes());
            }
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}