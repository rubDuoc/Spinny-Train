package com.example.spinnytrain.data

/**
 * Cálculo de una sesión a partir de un entrenamiento: filtra los esquemas según el
 * enfoque elegido, ajusta los minutos por esquema según el nivel del jugador y suma
 * la duración de cada ejercicio. Usa funciones que devuelven funciones, funciones y
 * propiedades de extensión, y valida con require tanto la entrada como que la
 * sesión no supere el máximo recomendado para evitar lesiones.
 */
val nivelesDeJuego = listOf("Principiante", "Intermedio", "Avanzado")

val enfoquesDeSesion = listOf("Todos", "Derecho", "Revés", "Saque")

private const val MINUTOS_POR_HORA = 60

const val MINUTOS_MAXIMOS_DE_SESION = 120

data class PlanDeSesion(
    val esquemas: List<Esquema>,
    val minutosPorEsquema: Int,
    val minutosTotales: Int,
)

fun ajustePorNivel(nivel: String): (Int) -> Int = when (nivel) {
    "Principiante" -> { minutos -> minutos + minutos / 2 }
    "Avanzado" -> { minutos -> minutos - minutos / 5 }
    else -> { minutos -> minutos }
}

fun Esquema.trabaja(enfoque: String): Boolean {
    if (enfoque == enfoquesDeSesion.first()) return true
    val palabra = enfoque.lowercase()
    return palabra in nombre.lowercase() || palabra in descripcion.lowercase()
}

val Entrenamiento.requiereCompanero: Boolean
    get() = esquemas.any { "compañero" in it.descripcion.lowercase() }

fun Int.comoDuracion(): String {
    val horas = this / MINUTOS_POR_HORA
    val minutos = this % MINUTOS_POR_HORA
    return when {
        horas == 0 -> "$minutos min"
        minutos == 0 -> "$horas h"
        else -> "$horas h $minutos min"
    }
}

fun planificarSesion(
    entrenamiento: Entrenamiento,
    minutosPorEsquema: Int,
    nivel: String,
    enfoque: String,
): PlanDeSesion {
    require(minutosPorEsquema > 0) { "Los minutos por esquema deben ser mayores que cero" }

    val ajustar = ajustePorNivel(nivel)
    val minutosAjustados = ajustar(minutosPorEsquema)
    val esquemasElegidos = entrenamiento.esquemas.filter { it.trabaja(enfoque) }
    val ejercicios: List<Ejercicio> = listOf(entrenamiento.calentamiento) + esquemasElegidos
    val minutosTotales = ejercicios.sumOf { it.duracion(minutosAjustados) }

    require(minutosTotales <= MINUTOS_MAXIMOS_DE_SESION) {
        "La sesión duraría ${minutosTotales.comoDuracion()} y el máximo recomendado es de " +
            "${MINUTOS_MAXIMOS_DE_SESION.comoDuracion()}. Baja los minutos por esquema."
    }

    return PlanDeSesion(
        esquemas = esquemasElegidos,
        minutosPorEsquema = minutosAjustados,
        minutosTotales = minutosTotales,
    )
}
