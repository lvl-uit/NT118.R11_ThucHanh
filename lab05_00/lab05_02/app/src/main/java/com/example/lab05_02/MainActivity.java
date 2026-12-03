package com.example.lab05_02;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private ImageView Iv_AnhChon;
    private TextView Tv_KetQuaTop3;
    private Button Bt_ChonAnh, Bt_MoCamera;
    private ImageClassifierHelper classifierHelper;

    private final ActivityResultLauncher<String> galleryLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    xuLyAnhTuGallery(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Iv_AnhChon = findViewById(R.id.Iv_AnhChon);
        Tv_KetQuaTop3 = findViewById(R.id.Tv_KetQuaTop3);
        Bt_ChonAnh = findViewById(R.id.Bt_ChonAnh);
        Bt_MoCamera = findViewById(R.id.Bt_MoCamera);

        try {
            classifierHelper = new ImageClassifierHelper(this);
        } catch (IOException e) {
            Toast.makeText(this, "Lỗi nạp model MobileNet: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }

        Bt_ChonAnh.setOnClickListener(v -> galleryLauncher.launch("image/*"));

        Bt_MoCamera.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Lab05_02_UI01.class);
            startActivity(intent);
        });

    }

    private void xuLyAnhTuGallery(Uri imageUri) {
        try {
            Bitmap bitmap;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                ImageDecoder.Source source = ImageDecoder.createSource(getContentResolver(), imageUri);
                bitmap = ImageDecoder.decodeBitmap(source, (decoder, info, src) ->
                        decoder.setAllocator(ImageDecoder.ALLOCATOR_SOFTWARE)
                );
            } else {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
            }

            Iv_AnhChon.setImageBitmap(bitmap);

            if (classifierHelper != null) {
                String ketQuaTop3 = classifierHelper.classifyTop3(bitmap);
                Tv_KetQuaTop3.setText(ketQuaTop3);
            }
        } catch (IOException e) {
            Toast.makeText(this, "Không thể đọc ảnh: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (classifierHelper != null) {
            classifierHelper.close();
        }
    }
}