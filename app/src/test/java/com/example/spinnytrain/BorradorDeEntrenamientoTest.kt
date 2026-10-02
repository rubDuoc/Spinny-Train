package com.example.spinnytrain

import com.example.spinnytrain.data.BorradorDeEntrenamiento
import com.example.spinnytrain.data.Calentamiento
import com.example.spinnytrain.data.Entrenamiento
import com.example.spinnytrain.data.Esquema
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas del borrador con el que se arma un entrenamiento: la validación antes de
 * guardar, el rechazo de esquemas vacíos o repetidos y la precarga al editar uno
 * que ya existe.
 */
class BorradorDeEntrenamientoTest {

    @Test
    fun `un borrador vacio reporta los tres errores`() {
        val borrador = BorradorDeEntrenamiento()
        assertEquals(3, borrador.validar().size)
    }

    @Test
    fun `un borrador completo no reporta errores`() {
        val borrador = BorradorDeEntrenamiento().apply {
            nombre = "Rutina de prueba"
            calentamiento = "Diez minutos de golpes planos"
            agregarEsquema("Tres puntos de derecho", "El compañero bloquea")
        }
        assertTrue(borrador.validar().isEmpty())
    }

    @Test
    fun `no se acepta un esquema sin nombre`() {
        val borrador = BorradorDeEntrenamiento()
        assertFalse(borrador.agregarEsquema("   ", "Una descripción"))
        assertEquals(0, borrador.cantidadDeEsquemas)
    }

    @Test
    fun `no se acepta un esquema con un nombre ya usado`() {
        val borrador = BorradorDeEntrenamiento()
        assertTrue(borrador.agregarEsquema("Saque cortado", ""))
        assertFalse(borrador.agregarEsquema("Saque cortado", "Otra descripción"))
        assertEquals(1, borrador.cantidadDeEsquemas)
    }

    @Test
    fun `al quitar un esquema su nombre vuelve a estar disponible`() {
        val borrador = BorradorDeEntrenamiento()
        borrador.agregarEsquema("Saque cortado", "")
        borrador.quitarEsquema(borrador.listarEsquemas().first())

        assertEquals(0, borrador.cantidadDeEsquemas)
        assertTrue(borrador.agregarEsquema("Saque cortado", ""))
    }

    @Test
    fun `un esquema sin descripcion la deja vacia`() {
        val borrador = BorradorDeEntrenamiento()
        borrador.agregarEsquema("Saque cortado", "")
        assertEquals("", borrador.listarEsquemas().first().descripcion)
    }

    @Test
    fun `la lista de esquemas que entrega es una copia`() {
        val borrador = BorradorDeEntrenamiento()
        borrador.agregarEsquema("Saque cortado", "")
        val copia = borrador.listarEsquemas()
        borrador.agregarEsquema("Bloqueo de revés", "")

        assertEquals(1, copia.size)
        assertEquals(2, borrador.cantidadDeEsquemas)
    }

    @Test
    fun `editar precarga los datos del entrenamiento existente`() {
        val existente = Entrenamiento(
            nombre = "Rutina guardada",
            calentamiento = Calentamiento("Diez minutos de golpes planos", 10),
            esquemas = listOf(Esquema("Saque cortado", "Saque y salida")),
            id = 7,
            usuarioId = 3,
        )
        val borrador = BorradorDeEntrenamiento(existente)

        assertEquals("Rutina guardada", borrador.nombre)
        assertEquals("Diez minutos de golpes planos", borrador.calentamiento)
        assertEquals(1, borrador.cantidadDeEsquemas)
    }

    @Test
    fun `al editar se conservan el id y el dueno del entrenamiento`() {
        val existente = Entrenamiento(
            nombre = "Rutina guardada",
            calentamiento = Calentamiento("Diez minutos de golpes planos", 10),
            esquemas = listOf(Esquema("Saque cortado", "Saque y salida")),
            id = 7,
            usuarioId = 3,
        )
        val construido = BorradorDeEntrenamiento(existente).construir()

        assertEquals(7L, construido.id)
        assertEquals(3L, construido.usuarioId)
    }

    @Test
    fun `un entrenamiento nuevo se construye sin id y sin dueno`() {
        val construido = BorradorDeEntrenamiento().apply {
            nombre = "Rutina nueva"
            calentamiento = "Diez minutos"
            agregarEsquema("Saque cortado", "")
        }.construir()

        assertEquals(0L, construido.id)
        assertTrue(construido.esDelClub)
    }
}
