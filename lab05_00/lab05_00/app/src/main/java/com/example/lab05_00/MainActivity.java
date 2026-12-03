package com.example.lab05_00;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lab05_00.api.ApiService;
import com.example.lab05_00.model.Currency;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;


public class MainActivity extends AppCompatActivity {

    private TextView tvTerm;
    private TextView tvSource;
    private TextView tvUsdVnd;
    private Button btCallApi;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTerm = findViewById(R.id.tv_Term);
        tvSource = findViewById(R.id.tv_Source);
        tvUsdVnd = findViewById(R.id.tv_UsdVnd);
        btCallApi = findViewById(R.id.bt_CallApi);

        btCallApi.setOnClickListener(v -> {
            clickCallApi();
        });
    }

    private void clickCallApi() {
        //  http://apilayer.net/api/live?access_key=843d4d34ae72b3882e3db642c51e28e6&currencies=VND&source=USD&format=1
        ApiService.apiService.convertUsdToVnd(  "843d4d34ae72b3882e3db642c51e28e6",
                                                "VND",
                                                "USD",
                                                1).enqueue(new Callback<Currency>() {
            @Override
            public void onResponse(Call<Currency> call, Response<Currency> response) {
                Toast.makeText(MainActivity.this, "Call API Success", Toast.LENGTH_SHORT).show();

                Currency currency = response.body();
                if (currency != null && currency.isSuccess()) {
                    tvTerm.setText(currency.getTerms());
                    tvSource.setText(currency.getSource());
                    tvUsdVnd.setText(String.valueOf(currency.getQuotes().getUSDVND()));
                }
            }

            @Override
            public void onFailure(Call<Currency> call, Throwable throwable) {
                Toast.makeText(MainActivity.this, "Call API Failed", Toast.LENGTH_SHORT).show();
            }

        });
    }
}