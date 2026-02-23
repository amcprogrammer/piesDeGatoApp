package com.example.piesdegatoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.piesdegatoapp.ui.theme.PiesDeGatoAppTheme



//iports añadidos para que acepten los compsable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavController

//import para que encuentra la clase destino
import com.example.piesdegatoapp.navigation.Destino
import com.example.piesdegatoapp.pantallas.*

//para que vaya el boton de retroceder

import com.example.piesdegatoapp.viewmodels.PiesViewModel // Para que reconozca el ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


import androidx.lifecycle.viewmodel.compose.viewModel


import com.example.piesdegatoapp.data.DataStoreManager
import com.example.piesdegatoapp.viewmodels.UsuarioViewModel
import androidx.compose.runtime.collectAsState // Para observar el login
import androidx.navigation.compose.currentBackStackEntryAsState


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializamos el gestor del fichero local de usuario
        val dataStoreManager = DataStoreManager(this)

        enableEdgeToEdge()
        setContent {
            PiesDeGatoAppTheme {
                val navController = rememberNavController()
                val piesViewModel: PiesViewModel = viewModel()

                //  Inicializamos el ViewModel de Usuario pasándole el gestor del fichero
                val usuarioViewModel: UsuarioViewModel = viewModel(
                    factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            return UsuarioViewModel(dataStoreManager) as T
                        }
                    }
                )

                // se revisa el esta de loggin
                val estaLogueado by dataStoreManager.estaLogueado.collectAsState(initial = false)

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { MiTopBar(navController, piesViewModel) },

                    bottomBar = { MiBottomBar(navController) }
                ) { innerPadding ->

                    NavHost(
                        navController = navController,

                        startDestination = Destino.MenuPrincipal.ruta,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        //  PANTALLAS

                        composable(Destino.Login.ruta) {
                            PantallaLogin(navController, usuarioViewModel)
                        }
                        composable(Destino.Registro.ruta) {
                            PantallaRegistro(navController, usuarioViewModel)
                        }
                        composable(Destino.Perfil.ruta) {
                            // Si da false, es true entonces NO está logueado, le mandamos al Login
                            if (!estaLogueado) {
                                PantallaLogin(navController, usuarioViewModel)
                            } else {
                                // Si está logueado,  mostramos su tabla de datos técnicos
                                PantallaPerfil(navController, usuarioViewModel)
                            }
                        }


                        composable(Destino.MenuPrincipal.ruta) { PantallaMenuPrincipal(navController) }
                        composable(Destino.Buscador.ruta) {
                            PantallaBuscador(navController, piesViewModel)
                        }

                        composable(Destino.Detalle.ruta) { PantallaDetalle(viewModel = piesViewModel, navController = navController) }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiTopBar(navController: NavController, viewModel: PiesViewModel) {
    // Esto hace que navBackStackEntry contenga la pantalla actual
    // , y se actualice automáticamente cuando cambies de pantalla.
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route

    TopAppBar(
        title = { Text(viewModel.marcaSeleccionada ?: "Pies de Gato", color = Color.White) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary),
    //EL BOTON DE VOLVER ATRAS
        navigationIcon = {
            //Priemr Comprbacion: si hay una pantalla antes de la actual
            // muestra la flecha, si no, no.
            if (navController.previousBackStackEntry != null) {
                IconButton(onClick = {
                    // SI ESTAMOS EN EL BUSCADOR Y HAY MARCA: SI echamos para atras,
                    // no actua el arrow back, se limpia e filtro,
                    // si no ahcemos esto y esta viendo pies de gato al volver a
                    // marcas te scaca al menu.
                    if (rutaActual == Destino.Buscador.ruta && viewModel.marcaSeleccionada != null) {
                        viewModel.marcaSeleccionada = null
                    } else {
                        // en el resto de casos normal, vuelve hacia atras
                        navController.popBackStack()
                    }
                }) {
                    //arrowback: flecha hacia la izquierda
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Atrás", tint = Color.White)
                }
            }
        }
    )
}

@Composable
fun MiBottomBar(navController: NavController) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary // azul shapire
    ) {

        // Menú Principal (Antes Inicio)
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Destino.MenuPrincipal.ruta) },
            icon = { Icon(Destino.MenuPrincipal.icono!!, contentDescription = "Inicio", tint = Color.White) },
            label = { Text("Menú", color = Color.White) }
        )

        // Buscador
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Destino.Buscador.ruta) },
            icon = { Icon(Destino.Buscador.icono!!, contentDescription = "Buscador", tint = Color.White) },
            label = { Text(Destino.Buscador.titulo, color = Color.White) }
        )



        // PERFIL
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Destino.Perfil.ruta) },
            icon = { Icon(Destino.Perfil.icono!!, contentDescription = "Perfil", tint = Color.White) },
            label = { Text(Destino.Perfil.titulo, color = Color.White) }
        )


    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {

    val navController = rememberNavController()
    val mockViewModel: PiesViewModel = viewModel()

    com.example.piesdegatoapp.ui.theme.PiesDeGatoAppTheme {
        Scaffold(
            //  pasamos loas bars
            topBar = { MiTopBar(navController, mockViewModel) },
            bottomBar = { MiBottomBar(navController) }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                PantallaMenuPrincipal(navController = navController)
            }
        }
    }
}

