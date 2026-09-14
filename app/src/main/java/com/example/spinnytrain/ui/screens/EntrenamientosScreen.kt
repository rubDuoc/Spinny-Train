package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.data.Entrenamiento
import com.example.spinnytrain.data.RepositorioEntrenamientos

@Composable
fun EntrenamientosScreen(
    onSeleccionarEntrenamiento: (Int) -> Unit,
    onCrearEntrenamiento: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text(
                text = "Rutinas listas para practicar. Toca una para ver su calentamiento y sus esquemas.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 4.dp),
            )
        }

        item {
            Button(
                onClick = onCrearEntrenamiento,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Nuevo entrenamiento")
            }
        }

        val entrenamientos = RepositorioEntrenamientos.todos

        items(entrenamientos.indices.toList()) { indice ->
            FilaEntrenamiento(
                entrenamiento = entrenamientos[indice],
                onClick = { onSeleccionarEntrenamiento(indice) },
            )
        }
    }
}

@Composable
private fun FilaEntrenamiento(entrenamiento: Entrenamiento, onClick: () -> Unit) {
    Card(onClick = onClick) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = entrenamiento.nombre, style = MaterialTheme.typography.titleMedium)

                AssistChip(
                    onClick = onClick,
                    label = { Text("${entrenamiento.esquemas.size} esquemas") },
                    modifier = Modifier.padding(top = 8.dp),
                )

                Text(
                    text = entrenamiento.calentamiento.resumen(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Ver detalle de ${entrenamiento.nombre}",
                modifier = Modifier.padding(start = 12.dp),
            )
        }
    }
}
