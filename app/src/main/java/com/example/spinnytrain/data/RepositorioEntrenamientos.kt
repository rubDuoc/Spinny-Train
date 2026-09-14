package com.example.spinnytrain.data

import androidx.compose.runtime.mutableStateListOf

/**
 * Fuente única de entrenamientos mientras la app está abierta: los dos del club
 * más los que el usuario crea en la sesión. No hay persistencia; al cerrar la app
 * los creados se pierden.
 */
object RepositorioEntrenamientos {
    private val creados = mutableStateListOf<Entrenamiento>()

    val todos: List<Entrenamiento>
        get() = entrenamientosDemo + creados

    fun agregar(entrenamiento: Entrenamiento) {
        creados.add(entrenamiento)
    }
}
