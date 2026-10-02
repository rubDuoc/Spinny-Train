package com.example.spinnytrain.navigation

object Rutas {
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR = "recuperar"
    const val PRINCIPAL = "principal"
    const val GOLPE_DETALLE = "golpeDetalle/{indice}"
    const val ENTRENAMIENTO_DETALLE = "entrenamientoDetalle/{id}"
    const val CREAR_ENTRENAMIENTO = "crearEntrenamiento"
    const val EDITAR_ENTRENAMIENTO = "editarEntrenamiento/{id}"
    const val PLANIFICAR_SESION = "planificarSesion/{id}"

    fun golpeDetalle(indice: Int) = "golpeDetalle/$indice"
    fun entrenamientoDetalle(id: Long) = "entrenamientoDetalle/$id"
    fun planificarSesion(id: Long) = "planificarSesion/$id"
    fun editarEntrenamiento(id: Long) = "editarEntrenamiento/$id"
}
