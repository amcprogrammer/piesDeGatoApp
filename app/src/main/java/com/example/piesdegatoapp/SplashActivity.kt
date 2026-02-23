package com.example.piesdegatoapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.piesdegatoapp.R
import com.example.piesdegatoapp.ui.theme.PiesDeGatoAppTheme
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            PiesDeGatoAppTheme {
                SplashScreen(
                    onTimeout = {
                        //  orden para ir de esta pantalla a MA
                        val intent = Intent(this@SplashActivity, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    // Iniciamos un efecto que dura 2 segundos
    LaunchedEffect(Unit) {
        delay(2000) // 2000 milisegundos
        onTimeout() // Ejecuta la función de salto
    }

    // Contenedor principal que ocupa toda la pantalla
    Box(
        modifier = Modifier
            .fillMaxSize() // Llena toda la pantalla
            .background(MaterialTheme.colorScheme.background), // Usa el fondo gris
        contentAlignment = Alignment.Center // Centra todo
    ) {
        // Columna para poner la imagen arriba y el texto abajo
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.pies_de_gato_logo),
                contentDescription = "Logo Pies de Gato",
                modifier = Modifier.size(170.dp) //Tamaño de la imagen
            )
            // espacio ntre la iamgen y el titulo
            Spacer(modifier = Modifier.height(20.dp))

            Text(

                text = "BUSCADOR\nPIES DE GATO",

                style = MaterialTheme.typography.displayLarge,

                textAlign = androidx.compose.ui.text.style.TextAlign.Center,

                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true) // Permite ver el diseño en el panel lateral
@Composable
fun SplashScreenPreview() {
    com.example.piesdegatoapp.ui.theme.PiesDeGatoAppTheme {
        SplashScreen(onTimeout = {})
    }
}