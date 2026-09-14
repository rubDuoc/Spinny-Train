package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.data.Entrenamiento
import com.example.spinnytrain.data.PlanDeSesion
import com.example.spinnytrain.data.comoDuracion
import com.example.spinnytrain.data.enfoquesDeSesion
import com.example.spinnytrain.data.nivelesDeJuego
import com.example.spinnytrain.data.planificarSesion
import com.example.spinnytrain.data.requiereCompanero
import com.example.spinnytrain.ui.components.ListaDesplegable
import com.example.spinnytrain.ui.components.MensajeAlerta
import com.example.spinnytrain.ui.components.TipoMensaje

/**
 * Pantalla que calcula una sesión sobre un entrenamiento. La entrada de minutos
 * se convierte con toInt() dentro de un try/catch: NumberFormatException si no es
 * un número e IllegalArgumentException si el planificador rechaza el valor. Como la
 * primera hereda de la segunda, se atrapa primero la más específica.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanificarSesionScreen(entrenamiento: Entrenamiento, onVolver: () -> Unit) {
    var nivel by remember { mutableStateOf(nivelesDeJuego.first()) }
    var minutosTexto by remember { mutableStateOf("") }
    var enfoque by remember { mutableStateOf(enfoquesDeSesion.first()) }
    var plan by remember { mutableStateOf<PlanDeSesion?>(null) }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    fun calcular() {
        try {
            plan = planificarSesion(entrenamiento, minutosTexto.trim().toInt(), nivel, enfoque)
            mensajeError = null
        } catch (excepcion: NumberFormatException) {
            plan = null
            mensajeError = "Escribe los minutos como un número entero"
        } catch (excepcion: IllegalArgumentException) {
            plan = null
            mensajeError = excepcion.message
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Planificar sesión") },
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
            Text(text = entrenamiento.nombre, style = MaterialTheme.typography.titleMedium)

            if (entrenamiento.requiereCompanero) {
                AssistChip(
                    onClick = {},
                    label = { Text("Necesita compañero") },
                    modifier = Modifier.padding(top = 8.dp),
                )
            }

            Encabezado("NIVEL")
            ListaDesplegable(
                opciones = nivelesDeJuego,
                seleccionada = nivel,
                onSeleccionar = { nivel = it },
            )

            Encabezado("MINUTOS POR ESQUEMA")
            OutlinedTextField(
                value = minutosTexto,
                onValueChange = { minutosTexto = it },
                label = { Text("Minutos") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
            )

            Encabezado("ENFOQUE")
            enfoquesDeSesion.forEach { opcion ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RadioButton(
                        selected = enfoque == opcion,
                        onClick = { enfoque = opcion },
                    )
                    Text(text = opcion)
                }
            }

            Button(
                onClick = { calcular() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
            ) {
                Text("Calcular")
            }

            mensajeError?.let { error ->
                MensajeAlerta(
                    mensaje = error,
                    tipo = TipoMensaje.ERROR,
                    modifier = Modifier.padding(top = 16.dp),
                )
            }

            plan?.let { planCalculado ->
                TarjetaPlan(
                    plan = planCalculado,
                    enfoque = enfoque,
                    modifier = Modifier.padding(top = 24.dp),
                )
            }
        }
    }
}

@Composable
private fun Encabezado(texto: String) {
    Text(
        text = texto,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = 24.dp, bottom = 8.dp),
    )
}

@Composable
private fun TarjetaPlan(plan: PlanDeSesion, enfoque: String, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = plan.minutosTotales.comoDuracion(),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "${plan.esquemas.size} esquemas de ${plan.minutosPorEsquema} min, más el calentamiento",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp),
            )

            if (plan.esquemas.isEmpty()) {
                Text(
                    text = "Ningún esquema de este entrenamiento trabaja $enfoque.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 12.dp),
                )
            } else {
                plan.esquemas.forEachIndexed { indice, esquema ->
                    Text(
                        text = "${indice + 1}. ${esquema.nombre}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = if (indice == 0) 12.dp else 4.dp),
                    )
                }
            }
        }
    }
}
