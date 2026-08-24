package com.example.spinnytrain.data

data class Usuario(
    val nombreUsuario: String,
    val contrasena: String,
    val nombreCompleto: String,
)

val usuariosDemo = listOf(
    Usuario("rspin", "1234", "Rubén Oyarzun"),
    Usuario("jperez", "abcd", "Juan Pérez"),
    Usuario("mgonzalez", "pass1", "María González"),
    Usuario("profe1", "coach2024", "Carlos Muñoz"),
    Usuario("alumno1", "pingpong", "Sofía Rojas"),
)
