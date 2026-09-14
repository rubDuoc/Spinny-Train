package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.data.Usuario
import com.example.spinnytrain.data.golpesDemo
import com.example.spinnytrain.data.nivelesDeJuego
import com.example.spinnytrain.ui.components.ListaDesplegable

private val manosHabiles = listOf("Diestro", "Zurdo")

@Composable
fun PerfilScreen(usuario: Usuario) {
    var nivelSeleccionado by remember { mutableStateOf(nivelesDeJuego.first()) }
    var manoSeleccionada by remember { mutableStateOf(manosHabiles.first()) }
    val golpesDominados = remember { mutableStateMapOf<String, Boolean>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
    ) {
        Text(text = usuario.nombreCompleto, style = MaterialTheme.typography.headlineSmall)
        Text(text = "@${usuario.nombreUsuario}", style = MaterialTheme.typography.bodyMedium)

        Text(
            text = "Nivel de juego",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 24.dp),
        )
        ListaDesplegable(
            opciones = nivelesDeJuego,
            seleccionada = nivelSeleccionado,
            onSeleccionar = { nivelSeleccionado = it },
        )

        Text(
            text = "Mano hábil",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 24.dp),
        )
        manosHabiles.forEach { mano ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(
                    selected = manoSeleccionada == mano,
                    onClick = { manoSeleccionada = mano },
                )
                Text(text = mano)
            }
        }

        Text(
            text = "Golpes que ya domino",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 24.dp),
        )
        golpesDemo.forEach { golpe ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(
                    checked = golpesDominados[golpe.nombre] ?: false,
                    onCheckedChange = { marcado -> golpesDominados[golpe.nombre] = marcado },
                )
                Text(text = golpe.nombre)
            }
        }
    }
}
