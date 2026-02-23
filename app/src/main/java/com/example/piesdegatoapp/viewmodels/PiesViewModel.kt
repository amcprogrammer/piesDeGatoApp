package com.example.piesdegatoapp.viewmodels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.piesdegatoapp.models.Pies_bbdd
import com.example.piesdegatoapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response



class PiesViewModel : ViewModel() {

    // Función para descargar datos de Render
    fun obtenerPies() {
        RetrofitClient.instance.getPies().enqueue(object : Callback<List<Pies_bbdd>> {
            override fun onResponse(call: Call<List<Pies_bbdd>>, response: Response<List<Pies_bbdd>>) {
                if (response.isSuccessful) {
                    //LO RELLENA AQUI
                    listaPies = response.body() ?: emptyList()
                }
            }
            override fun onFailure(call: Call<List<Pies_bbdd>>, t: Throwable) {
                listaPies = emptyList()
            }
        })
    }

    // donde se guarda toda las lista de pies
    var listaPies by mutableStateOf(listOf<Pies_bbdd>())

    //VAR QUE GUARDA LA  Marca pulsada
    var marcaSeleccionada by mutableStateOf<String?>(null)

    //VAR QUE GUARDA EL PIE SELECCIONADO
    var pieSeleccionado by mutableStateOf<Pies_bbdd?>(null)

    // derivedStateOf: se recalcula cuando cambia algun valor,
    // en este caso  marcaSeleccionada
    // sE encarag de filtrar
    // lsita filtrada tambien es un listOf
    val listaFiltrada by derivedStateOf {
        if (marcaSeleccionada == null) {
            emptyList<Pies_bbdd>()
        } else {
            listaPies.filter { it.marca.equals(marcaSeleccionada, ignoreCase = true) }
        }
    }


}