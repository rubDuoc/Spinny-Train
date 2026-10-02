package com.example.spinnytrain

import com.example.spinnytrain.data.Calentamiento
import com.example.spinnytrain.data.Entrenamiento
import com.example.spinnytrain.data.Esquema
import com.example.spinnytrain.data.ajustePorNivel
import com.example.spinnytrain.data.comoDuracion
import com.example.spinnytrain.data.planificarSesion
import com.example.spinnytrain.data.requiereCompanero
import com.example.spinnytrain.data.trabaja
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas del planificador de sesiones: el ajuste por nivel, el formato de la
 * duración, el filtro por enfoque y las dos validaciones que impiden una sesión
 * inválida o demasiado larga.
 */
class PlanificadorDeSesionTest {

    private val entrenamiento = Entrenamiento(
        nombre = "Entrenamiento de prueba",
        calentamiento = Calentamiento("Diez minutos de golpes planos", 10),
        esquemas = listOf(
            Esquema("Tres puntos de derecho", "El compañero bloquea de derecho"),
            Esquema("Dos puntos de revés", "El compañero bloquea de revés"),
            Esquema("Saque cortado", "Saque y salida con topspin"),
        ),
    )

    @Test
    fun `el nivel principiante agrega la mitad del tiempo`() {
        assertEquals(15, ajustePorNivel("Principiante")(10))
    }

    @Test
    fun `el nivel intermedio deja el tiempo igual`() {
        assertEquals(10, ajustePorNivel("Intermedio")(10))
    }

    @Test
    fun `el nivel avanzado descuenta un quinto del tiempo`() {
        assertEquals(8, ajustePorNivel("Avanzado")(10))
    }

    @Test
    fun `la duracion se muestra en minutos cuando no llega a una hora`() {
        assertEquals("45 min", 45.comoDuracion())
    }

    @Test
    fun `la duracion omite los minutos cuando son cero`() {
        assertEquals("2 h", 120.comoDuracion())
    }

    @Test
    fun `la duracion combina horas y minutos`() {
        assertEquals("1 h 25 min", 85.comoDuracion())
    }

    @Test
    fun `el enfoque Todos acepta cualquier esquema`() {
        assertTrue(entrenamiento.esquemas.all { it.trabaja("Todos") })
    }

    @Test
    fun `el enfoque filtra por la palabra en el nombre o la descripcion`() {
        assertTrue(entrenamiento.esquemas.first().trabaja("Derecho"))
        assertFalse(entrenamiento.esquemas.first().trabaja("Saque"))
    }

    @Test
    fun `un entrenamiento con esquemas de pareja requiere companero`() {
        assertTrue(entrenamiento.requiereCompanero)
    }

    @Test
    fun `el total suma el calentamiento y los esquemas elegidos`() {
        val plan = planificarSesion(entrenamiento, 10, "Intermedio", "Todos")
        assertEquals(3, plan.esquemas.size)
        assertEquals(40, plan.minutosTotales)
    }

    @Test
    fun `el enfoque reduce la cantidad de esquemas y el total`() {
        val plan = planificarSesion(entrenamiento, 10, "Intermedio", "Saque")
        assertEquals(1, plan.esquemas.size)
        assertEquals(20, plan.minutosTotales)
    }

    @Test
    fun `el calentamiento no se alarga con el nivel del jugador`() {
        val plan = planificarSesion(entrenamiento, 10, "Principiante", "Todos")
        assertEquals(15, plan.minutosPorEsquema)
        assertEquals(55, plan.minutosTotales)
    }

    @Test
    fun `se rechazan los minutos que no son positivos`() {
        assertThrows(IllegalArgumentException::class.java) {
            planificarSesion(entrenamiento, 0, "Intermedio", "Todos")
        }
    }

    @Test
    fun `se rechaza una sesion que supera las dos horas`() {
        assertThrows(IllegalArgumentException::class.java) {
            planificarSesion(entrenamiento, 40, "Intermedio", "Todos")
        }
    }
}
