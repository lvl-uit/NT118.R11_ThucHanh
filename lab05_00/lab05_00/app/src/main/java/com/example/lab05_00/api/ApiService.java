package com.example.lab05_00.api;

import com.example.lab05_00.model.Currency;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Query;

//  http://apilayer.net/api/live?access_key=843d4d34ae72b3882e3db642c51e28e6&currencies=VND&source=USD&format=1
public interface ApiService {
    Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd HH:mm:ss")
            .create();
    // khoi tao bo chuyen doi Json
    ApiService apiService = new Retrofit.Builder()
            .baseUrl("http://apilayer.net")
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiService.class);
    // khoi tao doi tuong retrofit

    @GET("api/live")
    Call<Currency> convertUsdToVnd(@Query("access_key") String access_Key,
                                   @Query("currencies") String currencies,
                                   @Query("source") String source,
                                   @Query("format") int format);
    // dinh nghia phuonng thuc goi API
}
