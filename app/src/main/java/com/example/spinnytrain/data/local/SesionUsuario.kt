package com.example.spinnytrain.data.local

import android.content.Context
import androidx.core.content.edit

/**
 * Sesión del usuario guardada con SharedPreferences. Solo persiste el id del
 * usuario autenticado: los datos completos se vuelven a leer de la base al arrancar,
 * para no mantener copias desactualizadas. Mientras haya un id guardado la
 * aplicación abre directo en la pantalla principal.
 */
object SesionUsuario {
    private const val ARCHIVO = "sesion_spinnytrain"
    private const val CLAVE_ID_USUARIO = "id_usuario"
    private const val SIN_SESION = -1L

    private lateinit var preferencias: android.content.SharedPreferences

    fun iniciar(context: Context) {
        if (!::preferencias.isInitialized) {
            preferencias = context.applicationContext
                .getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE)
        }
    }

    fun guardar(idUsuario: Long) {
        preferencias.edit { putLong(CLAVE_ID_USUARIO, idUsuario) }
    }

    fun idGuardado(): Long? = preferencias.getLong(CLAVE_ID_USUARIO, SIN_SESION)
        .takeIf { it != SIN_SESION }

    fun cerrar() {
        preferencias.edit { remove(CLAVE_ID_USUARIO) }
    }
}
