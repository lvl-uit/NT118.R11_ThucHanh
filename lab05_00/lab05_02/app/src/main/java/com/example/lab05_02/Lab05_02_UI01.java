package com.example.lab05_02;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.common.util.concurrent.ListenableFuture;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lab05_02_UI01 extends AppCompatActivity {

    private static final int REQUEST_CAMERA_PERMISSION = 100;

    private PreviewView Pv_Camera;
    private TextView Tv_KetQuaRealtime;
    private Button Bt_QuayLai;

    private ImageClassifierHelper classifierHelper;
    private ExecutorService cameraExecutor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab0502_ui01);

        Pv_Camera = findViewById(R.id.Pv_Camera);
        Tv_KetQuaRealtime = findViewById(R.id.Tv_KetQuaRealtime);
        Bt_QuayLai = findViewById(R.id.Bt_QuayLai);

        cameraExecutor = Executors.newSingleThreadExecutor();

        try {
            classifierHelper = new ImageClassifierHelper(this);
        } catch (IOException e) {
            Toast.makeText(this, "Lỗi nạp model: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }

        Bt_QuayLai.setOnClickListener(v -> finish());

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            khoiDongCamera();
        } else {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA_PERMISSION
            );
        }
    }

    private void khoiDongCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture =
                ProcessCameraProvider.getInstance(this);

        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

                // truyen hinh anh hien thi theo thoi gian thuc
                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(Pv_Camera.getSurfaceProvider());

                // truyen hinh anh vao model
                ImageAnalysis imageAnalysis = new ImageAnalysis.Builder()
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build();

                // phan tich khung hinh
                imageAnalysis.setAnalyzer(cameraExecutor, this::phanTichKhungHinh);

                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;

                cameraProvider.unbindAll();
                cameraProvider.bindToLifecycle(
                        this, cameraSelector, preview, imageAnalysis
                );

            } catch (ExecutionException | InterruptedException e) {
                Toast.makeText(this, "Không thể mở Camera: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }, ContextCompat.getMainExecutor(this));
    }

    private void phanTichKhungHinh(@NonNull ImageProxy imageProxy) {
        try {
            if (classifierHelper != null) {
                Bitmap rawBitmap = imageProxy.toBitmap();
                int rotationDegrees = imageProxy.getImageInfo().getRotationDegrees();
                Bitmap rotatedBitmap = xoayBitmap(rawBitmap, rotationDegrees);

                // chay model phan tich
                String ketQuaTop3 = classifierHelper.classifyTop3(rotatedBitmap);

                // hien thi ket qua
                runOnUiThread(() -> Tv_KetQuaRealtime.setText(ketQuaTop3));
            }
        } finally {
            imageProxy.close();
        }
    }

    private Bitmap xoayBitmap(Bitmap source, int degrees) {
        if (degrees == 0) return source;
        Matrix matrix = new Matrix();
        matrix.postRotate(degrees);
        return Bitmap.createBitmap(
                source, 0, 0, source.getWidth(), source.getHeight(), matrix, true
        );
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                khoiDongCamera();
            } else {
                Toast.makeText(this, "Bạn cần cấp quyền Camera để dùng chức năng này!", Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cameraExecutor != null) {
            cameraExecutor.shutdown();
        }
        if (classifierHelper != null) {
            classifierHelper.close();
        }
    }
}