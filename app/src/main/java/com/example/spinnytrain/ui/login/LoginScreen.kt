package com.example.spinnytrain.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.R
import com.example.spinnytrain.data.Usuario
import com.example.spinnytrain.data.usuariosDemo
import com.example.spinnytrain.util.reproducirSonidoExito
import com.example.spinnytrain.util.vibrarPorContrasenaIncorrecta

@Composable
fun LoginScreen(
    onLoginExitoso: (Usuario) -> Unit,
    onIrARegistro: () -> Unit,
    onIrARecuperar: () -> Unit,
) {
    val contexto = LocalContext.current
    var usuarioIngresado by remember { mutableStateOf("") }
    var contrasenaIngresada by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    fun intentarIniciarSesion() {
        if (usuarioIngresado.isBlank() || contrasenaIngresada.isBlank()) {
            mensajeError = "Completa usuario y contraseña"
            return
        }

        val usuarioEncontrado = usuariosDemo.find { it.nombreUsuario == usuarioIngresado }
        if (usuarioEncontrado == null || usuarioEncontrado.contrasena != contrasenaIngresada) {
            mensajeError = "Usuario o contraseña incorrectos"
            vibrarPorContrasenaIncorrecta(contexto)
            return
        }

        mensajeError = null
        reproducirSonidoExito()
        onLoginExitoso(usuarioEncontrado)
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

        Text(text = "Spinny Train", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Inicia sesión para continuar", style = MaterialTheme.typography.bodyMedium)

        OutlinedTextField(
            value = usuarioIngresado,
            onValueChange = { usuarioIngresado = it },
            label = { Text("Usuario") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
        )

        OutlinedTextField(
            value = contrasenaIngresada,
            onValueChange = { contrasenaIngresada = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
        )

        mensajeError?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp),
            )
        }

        Button(
            onClick = { intentarIniciarSesion() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
        ) {
            Text("Ingresar")
        }

        Text(
            text = "¿No tienes cuenta? Regístrate",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 24.dp)
                .clickable { onIrARegistro() },
        )

        Text(
            text = "¿Olvidaste tu contraseña?",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 8.dp)
                .clickable { onIrARecuperar() },
        )
    }
}
