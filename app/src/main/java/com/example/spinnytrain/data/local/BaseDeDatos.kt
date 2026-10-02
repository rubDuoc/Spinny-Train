package com.example.spinnytrain.data.local

import android.content.Context

/**
 * Punto único de acceso a la base de datos. MainActivity la inicia al arrancar la
 * aplicación con el contexto de aplicación, y los DAO se crean de forma perezosa la
 * primera vez que alguna pantalla los usa.
 */
object BaseDeDatos {
    private lateinit var helper: SpinnyTrainDbHelper

    val usuarios: UsuarioDao by lazy { UsuarioDao(helper) }
    val entrenamientos: EntrenamientoDao by lazy { EntrenamientoDao(helper) }
    val perfiles: PerfilDao by lazy { PerfilDao(helper) }

    fun iniciar(context: Context) {
        if (!::helper.isInitialized) {
            helper = SpinnyTrainDbHelper(context.applicationContext)
        }
    }
}
