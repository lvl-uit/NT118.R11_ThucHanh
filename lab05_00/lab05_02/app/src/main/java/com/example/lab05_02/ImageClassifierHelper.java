package com.example.lab05_02;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Color;

import org.tensorflow.lite.Interpreter;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class ImageClassifierHelper {

    private static final String MODEL_FILE = "model.tflite";
    private static final String LABEL_FILE = "labels.txt";
    private static final int INPUT_SIZE = 224;

    private final Interpreter interpreter;
    private final List<String> labels;
    private final int numClasses;

    private static class Recognition implements Comparable<Recognition> {
        final int index;
        final float confidence;

        Recognition(int index, float confidence) {
            this.index = index;
            this.confidence = confidence;
        }

        @Override
        public int compareTo(Recognition other) {
            return Float.compare(other.confidence, this.confidence);
        }
    }

    public ImageClassifierHelper(Context context) throws IOException {
        MappedByteBuffer modelBuffer = loadModelFile(context);
        interpreter = new Interpreter(modelBuffer);
        labels = loadLabels(context);

        int[] outputShape = interpreter.getOutputTensor(0).shape();
        numClasses = outputShape[1];
    }

    private MappedByteBuffer loadModelFile(Context context) throws IOException {
        AssetFileDescriptor fileDescriptor = context.getAssets().openFd(MODEL_FILE);
        FileInputStream inputStream = new FileInputStream(fileDescriptor.getFileDescriptor());
        FileChannel fileChannel = inputStream.getChannel();
        long startOffset = fileDescriptor.getStartOffset();
        long declaredLength = fileDescriptor.getDeclaredLength();
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
    }

    private List<String> loadLabels(Context context) throws IOException {
        List<String> labelList = new ArrayList<>();
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.getAssets().open(LABEL_FILE))
        );
        String line;
        while ((line = reader.readLine()) != null) {
            labelList.add(line.trim());
        }
        reader.close();
        return labelList;
    }

    public String classifyTop3(Bitmap originalBitmap) {
        Bitmap resizedBitmap = Bitmap.createScaledBitmap(
                originalBitmap, INPUT_SIZE, INPUT_SIZE, true
        );

        float[][][][] input = new float[1][INPUT_SIZE][INPUT_SIZE][3];
        for (int y = 0; y < INPUT_SIZE; y++) {
            for (int x = 0; x < INPUT_SIZE; x++) {
                int pixel = resizedBitmap.getPixel(x, y);
                input[0][y][x][0] = Color.red(pixel) / 255.0f;
                input[0][y][x][1] = Color.green(pixel) / 255.0f;
                input[0][y][x][2] = Color.blue(pixel) / 255.0f;
            }
        }

        float[][] output = new float[1][numClasses];
        interpreter.run(input, output);

        List<Recognition> recognitions = new ArrayList<>();
        for (int i = 0; i < numClasses; i++) {
            recognitions.add(new Recognition(i, output[0][i]));
        }
        Collections.sort(recognitions);

        StringBuilder resultBuilder = new StringBuilder();
        int topK = Math.min(3, recognitions.size());
        for (int i = 0; i < topK; i++) {
            Recognition rec = recognitions.get(i);
            String labelName = (rec.index < labels.size())
                    ? labels.get(rec.index)
                    : "Unknown (" + rec.index + ")";
            float percent = rec.confidence * 100.0f;

            resultBuilder.append(String.format(
                    Locale.getDefault(),
                    "Top %d: %s (%.2f%%)",
                    (i + 1), labelName, percent
            ));
            if (i < topK - 1) {
                resultBuilder.append("\n");
            }
        }
        return resultBuilder.toString();
    }

    public void close() {
        if (interpreter != null) {
            interpreter.close();
        }
    }
}
