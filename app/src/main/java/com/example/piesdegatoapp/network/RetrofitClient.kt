package com.example.piesdegatoapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory // Para convertir el JSON de Render a Kotlin


object RetrofitClient {

    // 1. La URL al server de render
    private const val BASE_URL = "https://api-pies-de-gato.onrender.com/"

    // by lazy: Esto significa que solo se conectará cuando la app lo pida por primera vez
    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // Configuramos la dirección del servidor
            .addConverterFactory(GsonConverterFactory.create()) // Decimos que use GSON
            .build() // Construimos el cliente
            .create(ApiService::class.java) // Conectamos con tu interfaz ApiService
    }
}