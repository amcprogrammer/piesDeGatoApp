package com.example.piesdegatoapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector



// LOS CONECTORES

//LA CLASE PRINCIAPL , LUEGO VAN LOS OBJETOS QUE HACEN DE RUTA
sealed class Destino(val ruta: String, val titulo: String, val icono: ImageVector? = null) {

    //MENU
    object MenuPrincipal : Destino("menu_principal", "Pies de Gato", Icons.Default.Home)

    //Buscador
    object Buscador : Destino("buscador", "Buscador", Icons.Default.Search)



    //LOGIN
    object Login : Destino("login", "Acceso Usuario")

    // Perfil
    object Perfil : Destino("perfil", "Mi Perfil", Icons.Default.Person)


    // ruta para la ficha tecnica de los peis de gato
    object Detalle : Destino("detalle", "Detalle del Pie")


    //ruta para la pantalla de registro
    object Registro : Destino("registro", "Crear Cuenta")

}