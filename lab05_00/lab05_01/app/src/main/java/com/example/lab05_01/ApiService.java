package com.example.lab05_01;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {
    @POST("login.php")
    Call<LoginResponse> checkLogin(@Body User user);

    @POST("register.php")
    Call<LoginResponse> registerUser(@Body User user);

    @GET("get_users.php")
    Call<List<User>> getAllUsers();
}
