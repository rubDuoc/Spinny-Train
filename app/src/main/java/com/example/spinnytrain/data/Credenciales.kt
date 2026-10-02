package com.example.spinnytrain.data

import java.security.MessageDigest

/**
 * Reglas de las credenciales, sin dependencias de Android para poder probarlas con
 * JUnit. Las contraseñas nunca se guardan en texto plano: la base almacena el hash
 * SHA-256 y el inicio de sesión compara hashes, no contraseñas.
 */
const val LARGO_MINIMO_CONTRASENA = 4

fun hashDeContrasena(contrasena: String): String =
    MessageDigest.getInstance("SHA-256")
        .digest(contrasena.toByteArray())
        .joinToString("") { byte -> "%02x".format(byte) }

fun validarRegistro(
    nombreUsuario: String,
    nombre: String,
    apellido: String,
    correo: String,
    contrasena: String,
): List<String> {
    val errores = mutableListOf<String>()
    if (nombreUsuario.isBlank()) errores.add("Escribe un nombre de usuario")
    if (nombre.isBlank()) errores.add("Escribe tu nombre")
    if (apellido.isBlank()) errores.add("Escribe tu apellido")
    if (!correoEsValido(correo)) errores.add("Escribe un correo válido")
    if (contrasena.length < LARGO_MINIMO_CONTRASENA) {
        errores.add("La contraseña debe tener al menos $LARGO_MINIMO_CONTRASENA caracteres")
    }
    return errores
}

fun correoEsValido(correo: String): Boolean {
    val partes = correo.trim().split("@")
    if (partes.size != 2) return false
    val (nombre, dominio) = partes
    return nombre.isNotBlank() && dominio.contains(".") && !dominio.startsWith(".") && !dominio.endsWith(".")
}
