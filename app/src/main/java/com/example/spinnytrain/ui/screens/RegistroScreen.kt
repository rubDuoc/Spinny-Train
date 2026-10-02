package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.data.local.BaseDeDatos
import com.example.spinnytrain.data.validarRegistro
import com.example.spinnytrain.ui.components.MensajeAlerta
import com.example.spinnytrain.ui.components.TipoMensaje

@Composable
fun RegistroScreen(onIrALogin: () -> Unit) {
    var nombreUsuario by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var mensajeConfirmacion by remember { mutableStateOf<String?>(null) }
    var errores by remember { mutableStateOf<List<String>>(emptyList()) }

    fun registrar() {
        errores = validarRegistro(nombreUsuario, nombre, apellido, correo, contrasena)
        if (errores.isNotEmpty()) {
            mensajeConfirmacion = null
            return
        }

        val idCreado = BaseDeDatos.usuarios.insertar(nombreUsuario, contrasena, nombre, apellido, correo)
        if (idCreado == -1L) {
            mensajeConfirmacion = null
            errores = listOf("Ese nombre de usuario ya está registrado")
            return
        }

        errores = emptyList()
        mensajeConfirmacion = "Cuenta creada. Ya puedes iniciar sesión con $nombreUsuario"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "Crear cuenta", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = nombreUsuario,
            onValueChange = { nombreUsuario = it },
            label = { Text("Nombre de usuario") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        )

        OutlinedTextField(
            value = apellido,
            onValueChange = { apellido = it },
            label = { Text("Apellido") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        )

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        )

        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        )

        if (errores.isNotEmpty()) {
            MensajeAlerta(
                mensaje = errores.joinToString(separator = "\n"),
                tipo = TipoMensaje.ERROR,
                modifier = Modifier.padding(top = 12.dp),
            )
        }

        mensajeConfirmacion?.let { mensaje ->
            MensajeAlerta(
                mensaje = mensaje,
                tipo = TipoMensaje.CONFIRMACION,
                modifier = Modifier.padding(top = 12.dp),
            )
        }

        Button(
            onClick = { registrar() },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
        ) {
            Text("Registrarme")
        }

        Text(
            text = "Ya tengo cuenta",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 24.dp)
                .clickable { onIrALogin() },
        )
    }
}
