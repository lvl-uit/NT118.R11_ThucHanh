package com.example.lab03_00;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Lab3_Cau01_main extends AppCompatActivity {

    EditText edtHoTen, edtCMND, edtBoSung;
    RadioGroup rgBangCap;
    CheckBox cbDocBao, cbDocSach, cbDocCoding;
    Button btnGui;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab3_cau01_main);

        edtHoTen = findViewById(R.id.edt_HoTen);
        edtCMND = findViewById(R.id.edt_CMND);
        edtBoSung = findViewById(R.id.edt_BoSung);
        rgBangCap = findViewById(R.id.rg_BangCap);
        cbDocBao = findViewById(R.id.checkBox_DocBao);
        cbDocSach = findViewById(R.id.checkBox_DocSach);
        cbDocCoding = findViewById(R.id.checkBox_DocCoding);
        btnGui = findViewById(R.id.btn_Gui);

        btnGui.setOnClickListener(v -> {
            String hoTen = edtHoTen.getText().toString().trim();
            String cmnd = edtCMND.getText().toString().trim();

            if (hoTen.isEmpty() || hoTen.length() < 3) {
                Toast.makeText(Lab3_Cau01_main.this, "Họ tên không được để trống và phải có ít nhất 3 ký tự!", Toast.LENGTH_SHORT).show();
                edtHoTen.requestFocus();
                return;
            }

            if (cmnd.length() != 9) {
                Toast.makeText(Lab3_Cau01_main.this, "CMND phải đúng 9 chữ số!", Toast.LENGTH_SHORT).show();
                edtCMND.requestFocus();
                return;
            }

            int ChonBangCapId = rgBangCap.getCheckedRadioButtonId();
            RadioButton rbChon = findViewById(ChonBangCapId);
            String bangCap = rbChon.getText().toString();

            if (!cbDocBao.isChecked() && !cbDocSach.isChecked() && !cbDocCoding.isChecked()) {
                Toast.makeText(Lab3_Cau01_main.this, "Sở thích phải chọn ít nhất 1 chọn lựa!", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder soThich = new StringBuilder();
            if (cbDocBao.isChecked()) soThich.append(cbDocBao.getText().toString()).append(" - ");
            if (cbDocSach.isChecked()) soThich.append(cbDocSach.getText()).append(" - ");
            if (cbDocCoding.isChecked()) soThich.append(cbDocCoding.getText()).append(" - ");

            String strSoThich = soThich.substring(0, soThich.length() - 3);

            String boSung = edtBoSung.getText().toString().trim();

            String fullData = "Họ tên: " + hoTen + "\n"
                    + "CMND: " + cmnd + "\n"
                    + "Bằng cấp: " + bangCap + "\n"
                    + "Sở thích: " + strSoThich + "\n"
                    + "--------------------------------------------\n"
                    + "Thông tin bổ sung:\n"
                    + boSung + "\n"
                    + "--------------------------------------------";

            Bundle mybundle = new Bundle();
            mybundle.putString("thongtin", fullData);

            Intent myintent = new Intent(Lab3_Cau01_main.this, Lab3_Cau01_child.class);
            myintent.putExtra("mypackage", mybundle);
            startActivity(myintent);
        });
    }
}