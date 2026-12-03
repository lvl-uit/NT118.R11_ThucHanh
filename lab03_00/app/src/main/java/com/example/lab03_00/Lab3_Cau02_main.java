package com.example.lab03_00;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.mariuszgromada.math.mxparser.Expression;

public class Lab3_Cau02_main extends AppCompatActivity {

    private EditText edtDisplay;
    private final StringBuilder expressionBuilder = new StringBuilder();
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab3_cau02_main);

        edtDisplay = findViewById(R.id.edt_Display);

        int[] numericButtonIds = {
                R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
                R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9
        };

        for (int id : numericButtonIds) {
            Button btn = findViewById(id);
            btn.setOnClickListener(v -> appendNumber(btn.getText().toString()));
        }

        findViewById(R.id.btn_Dot).setOnClickListener(v -> appendDot());

        findViewById(R.id.btn_Cong).setOnClickListener(v -> appendOperator("+"));
        findViewById(R.id.btn_Tru).setOnClickListener(v -> appendOperator("-"));
        findViewById(R.id.btn_Nhan).setOnClickListener(v -> appendOperator("×"));
        findViewById(R.id.btn_Chia).setOnClickListener(v -> appendOperator("÷"));

        Button btnDelete = findViewById(R.id.btn_Delete);
        btnDelete.setOnClickListener(v -> deleteLastCharacter());
        btnDelete.setOnLongClickListener(v -> {
            clearAll();
            return true;
        });

        findViewById(R.id.btn_Bang).setOnClickListener(v -> calculateResult());
    }

    // Them So
    private void appendNumber(String number) {
        if (isResultDisplayed) {
            expressionBuilder.setLength(0);
            isResultDisplayed = false;
        }
        expressionBuilder.append(number);
        edtDisplay.setText(expressionBuilder.toString());
    }

    // Them '.'
    private void appendDot() {
        if (isResultDisplayed) {
            expressionBuilder.setLength(0);
            isResultDisplayed = false;
        }

        if (expressionBuilder.length() == 0 || isOperator(expressionBuilder.charAt(expressionBuilder.length() - 1))) {
            expressionBuilder.append("0.");
            edtDisplay.setText(expressionBuilder.toString());
            return;
        }

        int lastOperatorIndex = -1;
        for (int i = expressionBuilder.length() - 1; i >= 0; i--) {
            if (isOperator(expressionBuilder.charAt(i))) {
                lastOperatorIndex = i;
                break;
            }
        }

        String currentNumber = expressionBuilder.substring(lastOperatorIndex + 1);
        if (!currentNumber.contains(".")) {
            expressionBuilder.append(".");
            edtDisplay.setText(expressionBuilder.toString());
        }
    }

    // Them Phep Toan
    private void appendOperator(String op) {
        isResultDisplayed = false;

        if (expressionBuilder.length() == 0) {
            if (op.equals("-")) {
                expressionBuilder.append(op);
                edtDisplay.setText(expressionBuilder.toString());
            }
            return;
        }

        char lastChar = expressionBuilder.charAt(expressionBuilder.length() - 1);

        if (expressionBuilder.length() == 1 && lastChar == '-') {
            return;
        }

        if (isOperator(lastChar) || lastChar == '.') {
            expressionBuilder.setCharAt(expressionBuilder.length() - 1, op.charAt(0));
        } else {
            expressionBuilder.append(op);
        }

        edtDisplay.setText(expressionBuilder.toString());
    }

    // Xoa Ky Tu Cuoi
    private void deleteLastCharacter() {
        if (isResultDisplayed) {
            clearAll();
            return;
        }
        if (expressionBuilder.length() > 0) {
            expressionBuilder.deleteCharAt(expressionBuilder.length() - 1);
            edtDisplay.setText(expressionBuilder.toString());
        }
    }

    // Xoa Cac Phep Tinh Da Nhap
    private void clearAll() {
        expressionBuilder.setLength(0);
        isResultDisplayed = false;
        edtDisplay.setText("");
    }

    // Kiem Tra Phep Toan
    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '×' || c == '÷';
    }

    // Tinh Toan Bang Expression
    private void calculateResult() {
        String exp = expressionBuilder.toString();
        if (exp.isEmpty()) return;

        char lastChar = exp.charAt(exp.length() - 1);
        if (isOperator(lastChar)) {
            Toast.makeText(this, "Biểu thức chưa hoàn chỉnh!", Toast.LENGTH_SHORT).show();
            return;
        }

        String mathExp = exp.replace("×", "*").replace("÷", "/");

        try {
            Expression expression = new Expression(mathExp);
            double result = expression.calculate();

            if (Double.isNaN(result) || Double.isInfinite(result)) {
                Toast.makeText(this, "Biểu thức không hợp lệ hoặc chia cho 0!", Toast.LENGTH_SHORT).show();
                return;
            }

            String resultStr = (result == (long) result)
                    ? String.valueOf((long) result)
                    : String.valueOf(result);

            edtDisplay.setText(resultStr);
            expressionBuilder.setLength(0);
            expressionBuilder.append(resultStr);
            isResultDisplayed = true;

        } catch (Exception e) {
            Toast.makeText(this, "Lỗi tính toán!", Toast.LENGTH_SHORT).show();
        }
    }
}