// Pantalla que gestiona el perfil técnico del escalador
package com.example.piesdegatoapp.pantallas

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.piesdegatoapp.viewmodels.UsuarioViewModel
import com.example.piesdegatoapp.navigation.Destino

@Composable
fun PantallaPerfil(navController: NavController, viewModel: UsuarioViewModel) {
    var editando by remember { mutableStateOf(false) }

    // .imePadding() a la Column principal par que aparezca el teclado
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .imePadding()
    ) {

        //ROW: PARA QUE ESTEN LOS BOTONES EN LA MISMA FILA
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    viewModel.cerrarSesion {
                        navController.navigate(Destino.Login.ruta)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Cerrar sesión", color = Color.White)
            }

            Button(onClick = {
                if (editando) {
                    viewModel.guardarPerfilCompleto()
                }
                editando = !editando
            }) {
                Text(if (editando) "Guardar " else "Editar ")
                Icon(
                    if (editando) Icons.Default.Save else Icons.Default.Edit,
                    modifier = Modifier.size(18.dp),
                    contentDescription = null
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        //AQUI EL TITULO
        Text(
            text = "Mi perfil técnico",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // weight 1f para que la tabla ocupe todo lo posible horizonatmente
        Box(modifier = Modifier.weight(1f)) {
            if (!editando) {
                DisenoTablaPerfil(viewModel)
            } else {
                FormularioEdicion(viewModel)
            }
        }
    }
}

// LA TABLA, aqui se asocia la aprte visual con los valores del viiewModel
@Composable
fun DisenoTablaPerfil(viewModel: UsuarioViewModel) {
    Column(modifier = Modifier.fillMaxWidth().border(1.dp, Color.Gray)) {
        // Estructura: Variable a la izquierda | Valor a la derecha
        FilaCelda("Nombre real", viewModel.nombreReal)
        FilaCelda("Nivel de escalada", viewModel.nivelSeleccionado)
        FilaCelda("Tipo de escalada", viewModel.tiposEscalada.joinToString(", "))
        FilaCelda("Talla de pie", viewModel.tallaInput)
    }
}

//se define las filas por separado, s libertad
@Composable
fun FilaCelda(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(0.5.dp, Color.LightGray)
            .padding(12.dp)
    ) {
        // Izquierda: Variable
        Text(text = etiqueta, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        // Derecha: Valor (si está vacío, se queda en blanco como pediste)
        Text(text = valor, modifier = Modifier.weight(1f), color = Color.DarkGray)
    }
}

// cuando le damos a EDITAR sale esto
@Composable
fun FormularioEdicion(viewModel: UsuarioViewModel) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            //1. el nombre real
            OutlinedTextField(
                value = viewModel.nombreReal,
                onValueChange = { viewModel.nombreReal = it },
                label = { Text("Nombre real") },
                modifier = Modifier.fillMaxWidth()
            )

            //2. nvel escalada: un list of con numeros
            Text("Nivel de escalada (marca uno):", modifier = Modifier.padding(top = 8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("4", "5", "6", "7", "8", "9").forEach { nivel ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        RadioButton(
                            selected = (viewModel.nivelSeleccionado == nivel),
                            onClick = { viewModel.nivelSeleccionado = nivel }
                        )
                        Text(nivel)
                    }
                }
            }

            // 3. Tipo de escalada: con checkboxs
            Text("Tipo de escalada (puedes marcar varios):", modifier = Modifier.padding(top = 8.dp))
            val tipos = listOf("Rocódromo", "Deportivos", "Vías largas", "Boulder")
            tipos.forEach { tipo ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = viewModel.tiposEscalada.contains(tipo),
                        onCheckedChange = { marcada ->
                            if (marcada) viewModel.tiposEscalada.add(tipo)
                            else viewModel.tiposEscalada.remove(tipo)
                        }
                    )
                    Text(tipo)
                }
            }

            //4. Talla de pie
            OutlinedTextField(
                value = viewModel.tallaInput,
                onValueChange = { viewModel.tallaInput = it },
                label = { Text("Talla de pie (de 34 a 50)") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}