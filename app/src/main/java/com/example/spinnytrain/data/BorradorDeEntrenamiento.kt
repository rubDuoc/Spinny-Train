package com.example.spinnytrain.data

/**
 * Acumula los datos de un entrenamiento nuevo mientras el usuario lo arma. Los
 * esquemas viven en una lista privada y un conjunto de nombres evita repetirlos.
 * Implementa Validable para que la pantalla revise los errores antes de guardar.
 */
interface Validable {
    fun validar(): List<String>
}

class BorradorDeEntrenamiento() : Validable {
    var nombre = ""
    var calentamiento = ""
    private val esquemas = mutableListOf<Esquema>()
    private val nombresUsados = mutableSetOf<String>()
    private var idOriginal = 0L
    private var usuarioOriginal: Long? = null

    constructor(entrenamiento: Entrenamiento) : this() {
        nombre = entrenamiento.nombre
        calentamiento = entrenamiento.calentamiento.descripcion
        idOriginal = entrenamiento.id
        usuarioOriginal = entrenamiento.usuarioId
        entrenamiento.esquemas.forEach { esquema ->
            agregarEsquema(esquema.nombre, esquema.descripcion)
        }
    }

    val cantidadDeEsquemas: Int
        get() = esquemas.size

    fun agregarEsquema(nombre: String, descripcion: String): Boolean {
        val nombreLimpio = nombre.trim()
        if (nombreLimpio.isBlank() || nombreLimpio in nombresUsados) return false

        val esquema = if (descripcion.isBlank()) Esquema(nombreLimpio) else Esquema(nombreLimpio, descripcion.trim())
        esquemas.add(esquema)
        nombresUsados.add(nombreLimpio)
        return true
    }

    fun quitarEsquema(esquema: Esquema) {
        esquemas.remove(esquema)
        nombresUsados.remove(esquema.nombre)
    }

    fun listarEsquemas(): List<Esquema> = esquemas.toList()

    override fun validar(): List<String> {
        val errores = mutableListOf<String>()
        if (nombre.isBlank()) errores.add("Escribe un nombre para el entrenamiento")
        if (calentamiento.isBlank()) errores.add("Describe el calentamiento")
        if (esquemas.isEmpty()) errores.add("Agrega al menos un esquema")
        return errores
    }

    fun construir(): Entrenamiento = Entrenamiento(
        nombre = nombre.trim(),
        calentamiento = Calentamiento(calentamiento.trim(), MINUTOS_DE_CALENTAMIENTO),
        esquemas = esquemas.toList(),
        id = idOriginal,
        usuarioId = usuarioOriginal,
    )
}
