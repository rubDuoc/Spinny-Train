package com.example.spinnytrain.navigation

object Rutas {
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR = "recuperar"
    const val PRINCIPAL = "principal"
    const val GOLPE_DETALLE = "golpeDetalle/{indice}"
    const val ENTRENAMIENTO_DETALLE = "entrenamientoDetalle/{indice}"
    const val CREAR_ENTRENAMIENTO = "crearEntrenamiento"
    const val PLANIFICAR_SESION = "planificarSesion/{indice}"

    fun golpeDetalle(indice: Int) = "golpeDetalle/$indice"
    fun entrenamientoDetalle(indice: Int) = "entrenamientoDetalle/$indice"
    fun planificarSesion(indice: Int) = "planificarSesion/$indice"
}
