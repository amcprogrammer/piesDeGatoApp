package com.example.piesdegatoapp.network

import com.example.piesdegatoapp.models.Pies_bbdd
import retrofit2.Call // Clase para la llamada a la API
import retrofit2.http.GET // Método de petición HTTP

// manda una orden get
interface ApiService {

    @GET("PiesDeGato") // Esta es la ruta exacta que tienes en tu servidor
    fun getPies(): Call<List<Pies_bbdd>>
}