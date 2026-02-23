package com.example.piesdegatoapp.viewmodels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.piesdegatoapp.data.DataStoreManager
import kotlinx.coroutines.launch

class UsuarioViewModel(private val dataStoreManager: DataStoreManager) : ViewModel() {

    //LA PRIMARA ORDEN:  CARGAR LOS DATOS DE PERFIL
    init {
        cargarDatosPerfil()
    }

    //Variables para guardar los datos del usu: tanto del login
    // como del eprfil
    var nombreInput by mutableStateOf("")
    var passInput by mutableStateOf("")
    var emailInput by mutableStateOf("")

    var nombreReal by mutableStateOf("")
    var nivelSeleccionado by mutableStateOf("")
    var tiposEscalada = mutableStateListOf<String>()
    var tallaInput by mutableStateOf("")

    var mensajeError by mutableStateOf<String?>(null)

    // INCIA LA SESION ---
    fun iniciarSesion(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val preferencias = dataStoreManager.obtenerPreferencias()
                val nombreGuardado = preferencias[DataStoreManager.USER_NAME]
                val passGuardada = preferencias[DataStoreManager.PASSWORD]

                if (nombreInput.trim() == nombreGuardado && passInput == passGuardada) {
                    dataStoreManager.guardarSesionActiva(true)

                    // Cargamos los datos técnicos para que no salgan vacíos
                    cargarDatosPerfil()

                    mensajeError = null
                    onSuccess()
                } else {
                    mensajeError = "Usuario o contraseña incorrectos"
                }
            } catch (e: Exception) {
                mensajeError = "Error al leer los datos"
            }
        }
    }

    // REGISTRO
    fun registrarUsuario(onSuccess: () -> Unit) {
        if (nombreInput.isBlank() || passInput.isBlank() || emailInput.isBlank()) {
            mensajeError = "Campos obligatorios vacíos"
        } else if (passInput.length < 6) {
            mensajeError = "Mínimo 6 caracteres"
        } else {
            viewModelScope.launch {
                dataStoreManager.guardarUsuario(nombreInput.trim(), passInput, emailInput.trim())
                mensajeError = null
                onSuccess()
            }
        }
    }

    //  GUARDAR PERFIL
    fun guardarPerfilCompleto() {
        val tallaInt = tallaInput.toIntOrNull() ?: 0
    //para que no se guarden tallas fuera del rango especificado
        if (tallaInt !in 34..50) {
            tallaInput = ""
        }

        // jointoString:Convierte la lista de los checkboxes en una sola frase separada por comas
        val tiposComoTexto = tiposEscalada.joinToString(",")

        viewModelScope.launch {
            dataStoreManager.guardarPerfil(tallaInt, nivelSeleccionado, nombreReal, tiposComoTexto)
        }
    }

    // CERRAR SESIÓN
    fun cerrarSesion(onLogout: () -> Unit) {
        viewModelScope.launch {
            dataStoreManager.cerrarSesion()
            nombreInput = ""; passInput = ""; emailInput = ""
            nombreReal = ""; nivelSeleccionado = ""; tallaInput = ""
            tiposEscalada.clear()
            mensajeError = null
            onLogout()
        }
    }

    //  CARGAR DATOS
    fun cargarDatosPerfil() {
        viewModelScope.launch {
            val prefs = dataStoreManager.obtenerPreferencias()


            nombreReal = prefs[DataStoreManager.NOMBRE_REAL] ?: ""
            nivelSeleccionado = prefs[DataStoreManager.NIVEL] ?: ""

            val tallaGuardada = prefs[DataStoreManager.TALLA_PIE]
            tallaInput = if (tallaGuardada != null && tallaGuardada != 0) tallaGuardada.toString() else ""

            // Cargamos los tipos y los metemos de nuevo en la lista
            val tiposGuardados = prefs[DataStoreManager.TIPOS_ESCALADA] ?: ""
            tiposEscalada.clear()
            if (tiposGuardados.isNotEmpty()) {
                tiposEscalada.addAll(tiposGuardados.split(","))
            }
        }
    }
}