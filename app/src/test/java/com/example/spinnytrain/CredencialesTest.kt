package com.example.spinnytrain

import com.example.spinnytrain.data.correoEsValido
import com.example.spinnytrain.data.hashDeContrasena
import com.example.spinnytrain.data.validarRegistro
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas de las reglas de credenciales: que el hash sea estable y no devuelva la
 * contraseña, y que el registro rechace los datos incompletos o mal escritos.
 */
class CredencialesTest {

    @Test
    fun `el hash de una contrasena es siempre el mismo`() {
        assertEquals(hashDeContrasena("1234"), hashDeContrasena("1234"))
    }

    @Test
    fun `contrasenas distintas producen hashes distintos`() {
        assertNotEquals(hashDeContrasena("1234"), hashDeContrasena("12345"))
    }

    @Test
    fun `el hash nunca contiene la contrasena original`() {
        val contrasena = "pingpong"
        assertFalse(hashDeContrasena(contrasena).contains(contrasena))
    }

    @Test
    fun `el hash tiene el largo de un SHA-256 en hexadecimal`() {
        assertEquals(64, hashDeContrasena("cualquiera").length)
    }

    @Test
    fun `un registro completo no tiene errores`() {
        val errores = validarRegistro("rspin", "Rubén", "Oyarzun", "ruben@spinmaipu.cl", "1234")
        assertTrue(errores.isEmpty())
    }

    @Test
    fun `un registro vacio acumula un error por cada campo`() {
        val errores = validarRegistro("", "", "", "", "")
        assertEquals(5, errores.size)
    }

    @Test
    fun `una contrasena demasiado corta es rechazada`() {
        val errores = validarRegistro("rspin", "Rubén", "Oyarzun", "ruben@spinmaipu.cl", "123")
        assertEquals(1, errores.size)
    }

    @Test
    fun `se aceptan los correos bien formados`() {
        assertTrue(correoEsValido("ruben@spinmaipu.cl"))
        assertTrue(correoEsValido("ruben.oyarzun@duocuc.cl"))
    }

    @Test
    fun `se rechazan los correos mal formados`() {
        assertFalse(correoEsValido("ruben"))
        assertFalse(correoEsValido("ruben@"))
        assertFalse(correoEsValido("@spinmaipu.cl"))
        assertFalse(correoEsValido("ruben@spinmaipu"))
        assertFalse(correoEsValido("ruben@spinmaipu."))
    }
}
