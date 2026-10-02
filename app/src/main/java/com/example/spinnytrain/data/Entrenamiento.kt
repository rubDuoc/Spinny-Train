package com.example.spinnytrain.data

const val MINUTOS_DE_CALENTAMIENTO = 10

data class Entrenamiento(
    val nombre: String,
    val calentamiento: Calentamiento,
    val esquemas: List<Esquema>,
    val id: Long = 0,
    val usuarioId: Long? = null,
) {
    val esDelClub: Boolean
        get() = usuarioId == null
}

val entrenamientosDemo = listOf(
    Entrenamiento(
        nombre = "Derecho y revés en 3 puntos",
        calentamiento = Calentamiento(
            "10 minutos de golpes planos de derecho y revés con un compañero, o sombras si entrena solo.",
            MINUTOS_DE_CALENTAMIENTO,
        ),
        esquemas = listOf(
            Esquema(
                "3 puntos de derecho",
                "Golpear con derecho en los tres puntos de la mesa (esquina derecha, centro y esquina izquierda) mientras el compañero bloquea de derecho.",
            ),
            Esquema(
                "2 puntos de revés",
                "Golpear con revés en el punto inicial y en el centro de la mesa mientras el compañero bloquea de revés.",
            ),
            Esquema(
                "Salida de derecho",
                "Saque cortado; el compañero corta al derecho y se sale con topspin, cruzado o paralelo según lo que se quiera reforzar. Puede trabajarse como 3ra o 5ta pelota según el nivel del jugador.",
            ),
            Esquema(
                "Topspin contra topspin",
                "Ambos jugadores se ubican a distancia media o lejana e intercambian golpes de topspin de derecho.",
            ),
        ),
    ),
    Entrenamiento(
        nombre = "Desplazamientos de revés y salida con corte",
        calentamiento = Calentamiento(
            "10 minutos de golpes planos de derecho y revés con un compañero, o sombras si entrena solo.",
            MINUTOS_DE_CALENTAMIENTO,
        ),
        esquemas = listOf(
            Esquema(
                "Medio cuerpo afuera",
                "Derecho al centro de la mesa, luego un revés normal, y luego un derecho al lado derecho de la mesa; el compañero bloquea de revés.",
            ),
            Esquema(
                "Cuadrado de revés",
                "Cuatro golpes de revés en secuencia: uno normal, uno desplazándose hacia atrás, uno desplazándose hacia la derecha en la misma línea (al centro de la mesa) y uno desplazándose hacia adelante (encima de la mesa); el ciclo se repite. El compañero bloquea de revés.",
            ),
            Esquema(
                "Salida y contra",
                "Saque cortado, corte pesado al derecho, salida con topspin cargado (bomba) y contra del compañero encima de la mesa.",
            ),
            Esquema(
                "Esquema libre",
                "Los jugadores eligen libremente qué trabajar.",
            ),
        ),
    ),
)
