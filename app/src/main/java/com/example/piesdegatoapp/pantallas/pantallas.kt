package com.example.piesdegatoapp.pantallas

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.piesdegatoapp.navigation.Destino
import com.example.piesdegatoapp.viewmodels.UsuarioViewModel
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.example.piesdegatoapp.viewmodels.PiesViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.piesdegatoapp.models.Pies_bbdd
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import com.example.piesdegatoapp.R
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip

// MENÚ
@Composable
fun PantallaMenuPrincipal(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        BotonRedondoMenu("Buscador", Icons.Default.Search) { navController.navigate(Destino.Buscador.ruta) }
        BotonRedondoMenu("Mi perfil", Icons.Default.Person) { navController.navigate(Destino.Perfil.ruta) }

    }
}

@Composable
fun BotonRedondoMenu(titulo: String, icono: ImageVector, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.size(140.dp),
        shape = androidx.compose.foundation.shape.CircleShape,
        color = MaterialTheme.colorScheme.primary,
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icono, null, tint = Color.White, modifier = Modifier.size(35.dp))
            Spacer(Modifier.height(8.dp))
            Text(titulo, color = Color.White, style = MaterialTheme.typography.labelLarge)
        }
    }
}

//BUSCADOR
data class MarcaVisual(val nombre: String, val imagenRes: Int)


//primer pantalla del buscador donde se ven solo las amrcas
@Composable
fun PantallaBuscador(navController: NavController, viewModel: PiesViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val marcas = listOf(
        MarcaVisual("Tenaya", R.drawable.logo_tenaya),
        MarcaVisual("Boreal", R.drawable.logo_boreal),
        MarcaVisual("La Sportiva", R.drawable.logo_la_sportiva),
        MarcaVisual("Scarpa", R.drawable.logo_scarpa)
    )


    //
    //Esto hace que del pie de gato se vuelva a lista de modelos de X marca

    BackHandler(enabled = viewModel.marcaSeleccionada != null) {
        viewModel.marcaSeleccionada = null
        // Al hacer esto null, el "if (viewModel.marcaSeleccionada == null)"
        // de tu pantalla se activa y vuelve a mostrar los logos de marcas.
    }
    LaunchedEffect(Unit) { viewModel.obtenerPies() }

    //aqui pasa verse la columna con las marcas
    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        if (viewModel.marcaSeleccionada == null) {
            Text("Selecciona una marca",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp))
            LazyVerticalGrid(columns = GridCells.Fixed(1),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize().padding(8.dp)) {
    //OJO: GRID ITEMS HACE QUE NO TENGAMOS QUE ESCRIBIR LA MARCA CUATRO VECES
                gridItems(marcas) { marca ->
                    Card(modifier = Modifier
                        .fillMaxWidth().height(100.dp)
                        .clickable { viewModel.marcaSeleccionada = marca.nombre },
                        shape = RoundedCornerShape(15.dp)

                    )
                    {
                        Box(contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                            .padding(15.dp)

                            ) {
                            Image(
                                painter = painterResource(marca.imagenRes),
                                contentDescription = marca.nombre,
                                contentScale = ContentScale.Fit,
                                // EL CAMBIO ESTÁ AQUÍ: El .clip va pegado al Modifier
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(30.dp))
                            )

                        }
                    }
                }
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(items = viewModel.listaFiltrada, key = { it.id.toLong() }) { pie ->
                    CardItemPie(pie) {
                        viewModel.pieSeleccionado = pie
                        navController.navigate(Destino.Detalle.ruta)
                    }
                }
            }
        }
    }
}

@Composable
fun CardItemPie(pie: Pies_bbdd, onClick: () -> Unit) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .clickable { onClick() }, elevation = CardDefaults.cardElevation(6.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            AsyncImage(model = pie.foto, contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    //color blanco de fondo (para que encaje con la mayoria de las fotos)
                    .background(Color.White),
                    //fit para que no recorte la imagen
                contentScale = ContentScale.Fit)
            Text(pie.marca, style = MaterialTheme.typography.titleLarge)
            Text(pie.modelo, style = MaterialTheme.typography.bodyMedium)
            Text("${pie.precio} €", color = MaterialTheme.colorScheme.primary)
        }
    }
}

// PANTALLA LOGIN
@Composable
fun PantallaLogin(navController: NavController, viewModel: UsuarioViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Iniciar sesión", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = viewModel.nombreInput, onValueChange = { viewModel.nombreInput = it }, label = { Text("Usuario") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = viewModel.passInput, onValueChange = { viewModel.passInput = it }, label = { Text("Contraseña") }, modifier = Modifier.fillMaxWidth())
        Button(
            onClick = { viewModel.iniciarSesion { navController.navigate(Destino.MenuPrincipal.ruta) } },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) { Text("Entrar") }
        TextButton(onClick = { navController.navigate(Destino.Registro.ruta) }) { Text("¿No tienes cuenta? Regístrate aquí") }
        viewModel.mensajeError?.let { Text(it, color = Color.Red, modifier = Modifier.padding(top = 8.dp)) }
    }
}
