package com.example.spinnytrain

import com.example.spinnytrain.data.contrasenaEsSegura
import com.example.spinnytrain.data.correoEsValido
import com.example.spinnytrain.data.erroresDeContrasena
import com.example.spinnytrain.data.hashDeContrasena
import com.example.spinnytrain.data.usuariosDemo
import com.example.spinnytrain.data.validarRegistro
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas de las reglas de credenciales: que el hash sea estable y no devuelva la
 * contraseña, que el registro rechace los datos incompletos o mal escritos, y que
 * la política de contraseñas acepte las seguras y explique qué falta en las demás.
 */
class CredencialesTest {

    @Test
    fun `el hash de una contrasena es siempre el mismo`() {
        assertEquals(hashDeContrasena("Spin2024@"), hashDeContrasena("Spin2024@"))
    }

    @Test
    fun `contrasenas distintas producen hashes distintos`() {
        assertNotEquals(hashDeContrasena("Spin2024@"), hashDeContrasena("Spin2025@"))
    }

    @Test
    fun `el hash nunca contiene la contrasena original`() {
        val contrasena = "Pingpong1@"
        assertFalse(hashDeContrasena(contrasena).contains(contrasena))
    }

    @Test
    fun `el hash tiene el largo de un SHA-256 en hexadecimal`() {
        assertEquals(64, hashDeContrasena("cualquiera").length)
    }

    @Test
    fun `una contrasena con los cuatro requisitos es segura`() {
        assertTrue(contrasenaEsSegura("Spin2024@"))
    }

    @Test
    fun `una contrasena mas corta que el minimo no es segura`() {
        assertFalse(contrasenaEsSegura("Spin20@"))
    }

    @Test
    fun `una contrasena sin mayuscula no es segura`() {
        assertFalse(contrasenaEsSegura("spin2024@"))
    }

    @Test
    fun `una contrasena sin minuscula no es segura`() {
        assertFalse(contrasenaEsSegura("SPIN2024@"))
    }

    @Test
    fun `una contrasena sin numero no es segura`() {
        assertFalse(contrasenaEsSegura("SpinnyTrain@"))
    }

    @Test
    fun `una contrasena segura no genera requisitos pendientes`() {
        assertTrue(erroresDeContrasena("Spin2024@").isEmpty())
    }

    @Test
    fun `se informa un requisito por cada regla que no se cumple`() {
        assertEquals(3, erroresDeContrasena("abc").size)
    }

    @Test
    fun `todas las cuentas de demostracion cumplen la politica`() {
        assertTrue(usuariosDemo.all { contrasenaEsSegura(it.contrasena) })
    }

    @Test
    fun `un registro completo no tiene errores`() {
        val errores = validarRegistro("rspin", "Rubén", "Oyarzun", "ruben@spinmaipu.cl", "Spin2024@")
        assertTrue(errores.isEmpty())
    }

    @Test
    fun `un registro vacio reporta los cuatro campos y los cuatro requisitos`() {
        val errores = validarRegistro("", "", "", "", "")
        assertEquals(8, errores.size)
    }

    @Test
    fun `una contrasena demasiado corta es rechazada en el registro`() {
        val errores = validarRegistro("rspin", "Rubén", "Oyarzun", "ruben@spinmaipu.cl", "Spin20@")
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
