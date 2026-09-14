package com.example.spinnytrain.data

/**
 * Jerarquía de ejercicios de una sesión. Un entrenamiento tiene un calentamiento
 * y varios esquemas; ambos heredan de Ejercicio y cada uno decide cómo se presenta
 * y cuánto dura: el calentamiento tiene minutos fijos, el esquema usa los que
 * indique el usuario al planificar.
 */
open class Ejercicio(val nombre: String, val descripcion: String) {

    open fun resumen(): String = descripcion

    open fun duracion(minutosPorEsquema: Int): Int = minutosPorEsquema
}

class Calentamiento(descripcion: String, private val minutos: Int) : Ejercicio("Calentamiento", descripcion) {

    override fun resumen(): String = "$nombre: ${super.resumen()}"

    override fun duracion(minutosPorEsquema: Int): Int = minutos
}

class Esquema(nombre: String, descripcion: String) : Ejercicio(nombre, descripcion) {

    constructor(nombre: String) : this(nombre, "")
}
