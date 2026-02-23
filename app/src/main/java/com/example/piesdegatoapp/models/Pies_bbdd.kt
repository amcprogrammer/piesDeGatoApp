package com.example.piesdegatoapp.models


data class Pies_bbdd(
    val id: Int,
    val marca: String,
    val modelo: String,
    val foto: String,
    val precio: Double,
    val tipo_cierre: String,
    val material_suela: String,
    val rigidez: Int,
    val tipo_escalada: String,
    val descripcion: String
)