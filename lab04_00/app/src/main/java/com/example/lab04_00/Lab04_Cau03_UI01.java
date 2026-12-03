    package com.example.lab04_00;

    import android.os.Bundle;
    import android.os.Environment;
    import android.widget.Button;
    import android.widget.EditText;
    import android.widget.TextView;
    import android.widget.Toast;

    import androidx.activity.EdgeToEdge;
    import androidx.appcompat.app.AppCompatActivity;
    import androidx.core.graphics.Insets;
    import androidx.core.view.ViewCompat;
    import androidx.core.view.WindowInsetsCompat;

    import java.io.File;
    import java.io.FileInputStream;
    import java.io.FileOutputStream;
    import java.io.IOException;

    public class Lab04_Cau03_UI01 extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_lab04_cau03_ui01);

            EditText Edt_DuLieuNgoai = findViewById(R.id.Edt_DuLieuNgoai);
            Button Bt_LuuNgoai = findViewById(R.id.Bt_LuuNgoai);
            Button Bt_DocDuLieu = findViewById(R.id.Bt_DocDuLieu);
            Button Bt_ChiaSe = findViewById(R.id.Bt_ChiaSe);
            TextView Tv_KetQuaNgoai = findViewById(R.id.Tv_KetQuaNgoai);

            // Kiểm tra xem bộ nhớ ngoài có sẵn hay không
            if (!isExternalStorageWritable()) {
                Toast.makeText(this, "External Storage không sẵn sàng", Toast.LENGTH_SHORT).show();
                return;
            }

            // Lưu dữ liệu vào External Storage
            Bt_LuuNgoai.setOnClickListener(view -> {
                String data = Edt_DuLieuNgoai.getText().toString().trim();
                if (data.isEmpty()) {
                    Toast.makeText(this, "Vui lòng nhập dữ liệu", Toast.LENGTH_SHORT).show();
                    return;
                }

                File file = new File(getExternalFilesDir(null), "external.txt");
                try (FileOutputStream fos = new FileOutputStream(file, true)) {
                    fos.write((data + "\n").getBytes());
                    Toast.makeText(this, "Dữ liệu đã lưu vào External Storage", Toast.LENGTH_SHORT).show();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            // Đọc dữ liệu từ External Storage
            Bt_DocDuLieu.setOnClickListener(view -> {
                File file = new File(getExternalFilesDir(null), "external.txt");
                if (file.exists()) {
                    try (FileInputStream fis = new FileInputStream(file)) {
                        byte[] data = new byte[(int) file.length()];
                        fis.read(data);
                        Tv_KetQuaNgoai.setText(new String(data).trim());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    Tv_KetQuaNgoai.setText("Không có dữ liệu trong file external.txt");
                }
            });
        }

        // Kiểm tra xem có thể ghi vào External Storage không
        private boolean isExternalStorageWritable() {
            return Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED);
        }
    }