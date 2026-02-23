package com.example.piesdegatoapp.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.piesdegatoapp.viewmodels.PiesViewModel


import androidx.activity.compose.BackHandler
import androidx.navigation.NavController
//improts para que reconozca la variable sy fucniones
import com.example.piesdegatoapp.models.Pies_bbdd


@Composable
fun PantallaDetalle(viewModel: PiesViewModel,navController: NavController) {

    BackHandler {

        // nos devuelva al buscador, este seguirá mostrando la lista filtrada.
        navController.popBackStack()
    }

    // Obtenemos el pie de gato guardado en el ViewModel
    val pie = viewModel.pieSeleccionado

    // Si por algún motivo es nulo, mostramos un aviso
    if (pie == null) {
        Text("No se ha seleccionado ningún modelo")
        return
    }

    // conetenedor para gaurdarlo todo
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color.White) // Fondo limpio, sin Cards
    ) {
        // 1. la imagen
        AsyncImage(
            model = pie.foto,
            contentDescription = pie.modelo,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentScale = ContentScale.Fit
        )

        Column(modifier = Modifier.padding(16.dp)) {
            // Títulos
            Text(text = pie.marca, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
            Text(text = pie.modelo, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(24.dp))

            //  titulo de la tabla
            Text(text = "Especificaciones Técnicas", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))

            // Contenedor de la tabla
            Column(modifier = Modifier.border(1.dp, Color.LightGray)) {
                FilaTabla("Precio", "${pie.precio} €")
                FilaTabla("Cierre", pie.tipo_cierre)
                FilaTabla("Suela", pie.material_suela)
                FilaTabla("Rigidez", "${pie.rigidez} / 5")
                FilaTabla("Uso ideal", pie.tipo_escalada)
            }

            Spacer(modifier = Modifier.height(24.dp))

            //DESCRIPCIÓN
            Text(text = "Descripción", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = pie.descripcion, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
        }
    }
}

// Composable donde creamos como se vera cada fila de la tabla
@Composable
fun FilaTabla(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(0.5.dp, Color.LightGray) // Línea divisoria
            .padding(12.dp)
    ) {
        Text(
            text = etiqueta,
            modifier = Modifier.weight(1f), // Ocupa la mitad izquierda
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = valor,
            modifier = Modifier.weight(1f), // Ocupa la mitad derecha
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}