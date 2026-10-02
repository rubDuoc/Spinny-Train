package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.data.Entrenamiento
import com.example.spinnytrain.data.Esquema
import com.example.spinnytrain.data.RepositorioEntrenamientos

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntrenamientoDetalleScreen(
    entrenamiento: Entrenamiento,
    onVolver: () -> Unit,
    onPlanificar: () -> Unit,
    onEditar: () -> Unit,
    onEliminado: () -> Unit,
) {
    var pidiendoConfirmacion by remember { mutableStateOf(false) }

    if (pidiendoConfirmacion) {
        AlertDialog(
            onDismissRequest = { pidiendoConfirmacion = false },
            title = { Text("Eliminar entrenamiento") },
            text = { Text("Se eliminará \"${entrenamiento.nombre}\" y sus esquemas. Esta acción no se puede deshacer.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        pidiendoConfirmacion = false
                        RepositorioEntrenamientos.eliminar(entrenamiento.id)
                        onEliminado()
                    },
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { pidiendoConfirmacion = false }) {
                    Text("Cancelar")
                }
            },
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(entrenamiento.nombre) },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
            )
        },
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = entrenamiento.calentamiento.resumen(),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp),
                )
            }

            Button(
                onClick = onPlanificar,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
            ) {
                Text("Planificar sesión")
            }

            if (!entrenamiento.esDelClub) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OutlinedButton(onClick = onEditar, modifier = Modifier.weight(1f)) {
                        Text("Editar")
                    }
                    OutlinedButton(
                        onClick = { pidiendoConfirmacion = true },
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("Eliminar")
                    }
                }
            }

            Text(
                text = "RESUMEN",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 24.dp, bottom = 8.dp),
            )

            TablaEsquemas(entrenamiento.esquemas)

            Text(
                text = "PASO A PASO",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 32.dp),
            )

            entrenamiento.esquemas.forEachIndexed { indice, esquema ->
                PasoEsquema(
                    numero = indice + 1,
                    esquema = esquema,
                    modifier = Modifier.padding(top = 20.dp),
                )
            }
        }
    }
}

@Composable
private fun TablaEsquemas(esquemas: List<Esquema>, modifier: Modifier = Modifier) {
    val bordeTabla = MaterialTheme.colorScheme.outline
    val formaTabla = RoundedCornerShape(12.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(formaTabla)
            .border(width = 1.dp, color = bordeTabla, shape = formaTabla),
    ) {
        FilaTabla(
            numero = "N°",
            esquema = "Esquema",
            estilo = MaterialTheme.typography.labelMedium,
            peso = FontWeight.Bold,
            modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant),
        )

        esquemas.forEachIndexed { indice, esquema ->
            HorizontalDivider(color = bordeTabla)
            FilaTabla(
                numero = (indice + 1).toString(),
                esquema = esquema.nombre,
                estilo = MaterialTheme.typography.bodyMedium,
                peso = FontWeight.Normal,
            )
        }
    }
}

@Composable
private fun FilaTabla(
    numero: String,
    esquema: String,
    estilo: TextStyle,
    peso: FontWeight,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Text(text = numero, style = estilo, fontWeight = peso, modifier = Modifier.width(32.dp))
        Text(text = esquema, style = estilo, fontWeight = peso)
    }
}

@Composable
private fun PasoEsquema(numero: Int, esquema: Esquema, modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(color = MaterialTheme.colorScheme.primary, shape = CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = numero.toString(),
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold,
            )
        }

        Column(modifier = Modifier.padding(start = 16.dp)) {
            Text(text = esquema.nombre, style = MaterialTheme.typography.titleMedium)
            Text(
                text = esquema.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
    }
}
