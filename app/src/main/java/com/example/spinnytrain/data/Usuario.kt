package com.example.spinnytrain.data

data class Usuario(
    val id: Long,
    val nombreUsuario: String,
    val nombre: String,
    val apellido: String,
    val correo: String,
) {
    val nombreCompleto: String
        get() = "$nombre $apellido"
}

data class Perfil(
    val nivel: String,
    val manoHabil: String,
)

data class UsuarioSemilla(
    val nombreUsuario: String,
    val contrasena: String,
    val nombre: String,
    val apellido: String,
) {
    val correo: String
        get() = "$nombreUsuario@spinmaipu.cl"
}

val usuariosDemo = listOf(
    UsuarioSemilla("rspin", "Spin2024@", "Rubén", "Oyarzun"),
    UsuarioSemilla("jperez", "Drive2024@", "Juan", "Pérez"),
    UsuarioSemilla("mgonzalez", "Saque2024@", "María", "González"),
    UsuarioSemilla("profe1", "Coach2024@", "Carlos", "Muñoz"),
    UsuarioSemilla("alumno1", "Pingpong1@", "Sofía", "Rojas"),
)
