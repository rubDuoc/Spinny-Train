package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.data.erroresDeContrasena
import com.example.spinnytrain.data.local.BaseDeDatos
import com.example.spinnytrain.ui.components.MensajeAlerta
import com.example.spinnytrain.ui.components.TipoMensaje
import com.example.spinnytrain.R

@Composable
fun RecuperarPasswordScreen(onIrALogin: () -> Unit) {
    var usuarioOCorreo by remember { mutableStateOf("") }
    var contrasenaNueva by remember { mutableStateOf("") }
    var mensajeConfirmacion by remember { mutableStateOf<String?>(null) }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    fun cambiarContrasena() {
        val requisitos = erroresDeContrasena(contrasenaNueva)
        if (requisitos.isNotEmpty()) {
            mensajeConfirmacion = null
            mensajeError = requisitos.joinToString(separator = "\n")
            return
        }

        val usuario = BaseDeDatos.usuarios.buscarPorNombreUsuarioOCorreo(usuarioOCorreo)
        if (usuario == null) {
            mensajeConfirmacion = null
            mensajeError = "No encontramos ninguna cuenta con ese usuario o correo"
            return
        }

        BaseDeDatos.usuarios.actualizarContrasena(usuario.id, contrasenaNueva)
        mensajeError = null
        mensajeConfirmacion = "Contraseña actualizada. Ya puedes iniciar sesión con la nueva"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(R.drawable.logo_spinny_train),
            contentDescription = "Logo de Spinny Train",
            modifier = Modifier
                .size(120.dp)
                .padding(bottom = 16.dp),
        )

        Text(text = "Recuperar contraseña", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = usuarioOCorreo,
            onValueChange = { usuarioOCorreo = it },
            label = { Text("Usuario o correo") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
        )

        OutlinedTextField(
            value = contrasenaNueva,
            onValueChange = { contrasenaNueva = it },
            label = { Text("Contraseña nueva") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        )

        mensajeError?.let { error ->
            MensajeAlerta(
                mensaje = error,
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
            onClick = { cambiarContrasena() },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
        ) {
            Text("Cambiar contraseña")
        }

        Text(
            text = "Volver a iniciar sesión",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 24.dp)
                .clickable { onIrALogin() },
        )
    }
}
