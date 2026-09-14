package com.example.spinnytrain.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class TipoMensaje { ERROR, CONFIRMACION }

@Composable
fun MensajeAlerta(mensaje: String, tipo: TipoMensaje, modifier: Modifier = Modifier) {
    val colorFondo = when (tipo) {
        TipoMensaje.ERROR -> MaterialTheme.colorScheme.errorContainer
        TipoMensaje.CONFIRMACION -> MaterialTheme.colorScheme.primaryContainer
    }
    val colorContenido = when (tipo) {
        TipoMensaje.ERROR -> MaterialTheme.colorScheme.onErrorContainer
        TipoMensaje.CONFIRMACION -> MaterialTheme.colorScheme.onPrimaryContainer
    }
    val icono = when (tipo) {
        TipoMensaje.ERROR -> Icons.Filled.Warning
        TipoMensaje.CONFIRMACION -> Icons.Filled.CheckCircle
    }
    val descripcionIcono = when (tipo) {
        TipoMensaje.ERROR -> "Error"
        TipoMensaje.CONFIRMACION -> "Confirmación"
    }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colorFondo),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icono,
                contentDescription = descripcionIcono,
                tint = colorContenido,
                modifier = Modifier.padding(end = 12.dp),
            )
            Text(
                text = mensaje,
                style = MaterialTheme.typography.bodyMedium,
                color = colorContenido,
            )
        }
    }
}
