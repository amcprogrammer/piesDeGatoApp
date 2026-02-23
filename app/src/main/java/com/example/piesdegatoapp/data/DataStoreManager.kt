package com.example.piesdegatoapp.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first

// esto es para crear un archivo que guarde el perfil
private val Context.dataStore by preferencesDataStore(name = "perfil_usuario")

class DataStoreManager(private val context: Context) {

    // hace que el ViewModel pueda acceder a los datos gaurdados
    suspend fun obtenerPreferencias() = context.dataStore.data.first()


//cambia el valor de esta logueado.
    suspend fun guardarSesionActiva(estaLogueado: Boolean) {
        context.dataStore.edit { it[IS_LOGGED_IN] = estaLogueado }
    }

    companion object {
        val USER_NAME = stringPreferencesKey("user_name")
        val PASSWORD = stringPreferencesKey("password")
        val EMAIL = stringPreferencesKey("email")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val TALLA_PIE = intPreferencesKey("talla_pie")
        val NIVEL = stringPreferencesKey("nivel")

        val NOMBRE_REAL = stringPreferencesKey("nombre_real")

        val TIPOS_ESCALADA = stringPreferencesKey("tipos_escalada")
    }

    // dice si la sesión esta activa o inactiva

    val estaLogueado: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[IS_LOGGED_IN] ?: false
    }
    // aqui se guardan las credeciales de guardado del viewModel lis var de data store.
    suspend fun guardarUsuario(nombre: String, pass: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[USER_NAME] = nombre
            prefs[PASSWORD] = pass
            prefs[EMAIL] = email
            prefs[IS_LOGGED_IN] = true
        }
    }

    //  guarda info del perfil tecnic en el data store
    suspend fun guardarPerfil(talla: Int, nivel: String, nombreR: String, tipos: String) {
        context.dataStore.edit { prefs ->
            prefs[TALLA_PIE] = if (talla in 34..50) talla else 0
            prefs[NIVEL] = nivel
            prefs[NOMBRE_REAL] = nombreR
            prefs[TIPOS_ESCALADA] = tipos
        }
    }


    //  La encragada de que se registre que el usu salio (cerro sesion)
    suspend fun cerrarSesion() {
        context.dataStore.edit { prefs ->

            prefs[IS_LOGGED_IN] = false
        }
    }
}