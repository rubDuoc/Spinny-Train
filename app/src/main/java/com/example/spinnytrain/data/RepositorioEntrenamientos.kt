package com.example.spinnytrain.data

import androidx.compose.runtime.mutableStateListOf
import com.example.spinnytrain.data.local.BaseDeDatos

/**
 * Fuente única de entrenamientos. Lee y escribe en SQLite a través del DAO y
 * mantiene una copia en una lista observable para que Compose se entere de los
 * cambios. Después de cada escritura vuelve a leer de la base, así la pantalla
 * nunca muestra algo distinto de lo que quedó guardado.
 */
object RepositorioEntrenamientos {
    private val cache = mutableStateListOf<Entrenamiento>()
    private var idUsuarioActual: Long = 0

    val todos: List<Entrenamiento>
        get() = cache

    fun refrescar(idUsuario: Long) {
        idUsuarioActual = idUsuario
        cache.clear()
        cache.addAll(BaseDeDatos.entrenamientos.listar(idUsuario))
    }

    fun obtener(idEntrenamiento: Long): Entrenamiento? = cache.find { it.id == idEntrenamiento }

    fun agregar(entrenamiento: Entrenamiento) {
        BaseDeDatos.entrenamientos.insertar(entrenamiento, idUsuarioActual)
        refrescar(idUsuarioActual)
    }

    fun actualizar(entrenamiento: Entrenamiento) {
        BaseDeDatos.entrenamientos.actualizar(entrenamiento)
        refrescar(idUsuarioActual)
    }

    fun eliminar(idEntrenamiento: Long) {
        BaseDeDatos.entrenamientos.eliminar(idEntrenamiento)
        refrescar(idUsuarioActual)
    }
}
