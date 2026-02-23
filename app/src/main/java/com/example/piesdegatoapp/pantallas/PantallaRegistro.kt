package com.example.piesdegatoapp.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.piesdegatoapp.viewmodels.UsuarioViewModel
import com.example.piesdegatoapp.navigation.Destino

// PARA REGSIITRAR NUEVOS ESCALADORES
@Composable
fun PantallaRegistro(navController: NavController, viewModel: UsuarioViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Crear cuenta", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        //Nombre_Usu
        OutlinedTextField(
            value = viewModel.nombreInput,
            onValueChange = { viewModel.nombreInput = it },
            label = { Text("Nombre de Usuario") },
            modifier = Modifier.fillMaxWidth()
        )

        //Email
        OutlinedTextField(
            value = viewModel.emailInput,
            onValueChange = { viewModel.emailInput = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        // CONTRA
        OutlinedTextField(
            value = viewModel.passInput,
            onValueChange = { viewModel.passInput = it },
            label = { Text("Contraseña (mín. 6 caracteres)") },
            modifier = Modifier.fillMaxWidth()
        )

        // boton de rregsitro
        Button(
            onClick = {
                viewModel.registrarUsuario {
                    // Si el registro es correcto, va directo al Menú
                    navController.navigate(Destino.MenuPrincipal.ruta)
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
        ) {
            Text("Registrarse y Entrar")
        }

        // Muestra errores de validación: OJO:esto mensajes salen con fun registrarUsuario
        viewModel.mensajeError?.let {
            Text(text = it, color = Color.Red, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

