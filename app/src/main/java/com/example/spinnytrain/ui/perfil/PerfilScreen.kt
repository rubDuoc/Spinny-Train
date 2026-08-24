package com.example.spinnytrain.ui.perfil

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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

private val nivelesDeJuego = listOf("Principiante", "Intermedio", "Avanzado")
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
        SelectorNivelDeJuego(
            nivelSeleccionado = nivelSeleccionado,
            onNivelSeleccionado = { nivelSeleccionado = it },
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SelectorNivelDeJuego(
    nivelSeleccionado: String,
    onNivelSeleccionado: (String) -> Unit,
) {
    var desplegado by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = desplegado,
        onExpandedChange = { desplegado = it },
    ) {
        OutlinedTextField(
            value = nivelSeleccionado,
            onValueChange = {},
            readOnly = true,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = desplegado) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true),
        )

        DropdownMenu(
            expanded = desplegado,
            onDismissRequest = { desplegado = false },
        ) {
            nivelesDeJuego.forEach { nivel ->
                DropdownMenuItem(
                    text = { Text(nivel) },
                    onClick = {
                        onNivelSeleccionado(nivel)
                        desplegado = false
                    },
                )
            }
        }
    }
}
