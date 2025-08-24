package com.example.api_parcial1 // O el paquete que estés usando

import com.example.apiparcial1.User
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    fun getUsers(): Call<List<User>>
}