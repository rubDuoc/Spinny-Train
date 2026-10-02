package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.data.BorradorDeEntrenamiento
import com.example.spinnytrain.data.Entrenamiento
import com.example.spinnytrain.data.Esquema
import com.example.spinnytrain.data.RepositorioEntrenamientos
import com.example.spinnytrain.ui.components.MensajeAlerta
import com.example.spinnytrain.ui.components.TipoMensaje

/**
 * Pantalla para armar un entrenamiento propio. La pantalla solo refleja el estado
 * del BorradorDeEntrenamiento: cada vez que se agrega o quita un esquema vuelve a
 * pedirle la lista, y al guardar le pide los errores antes de construirlo.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearEntrenamientoScreen(
    onGuardado: () -> Unit,
    onVolver: () -> Unit,
    entrenamientoAEditar: Entrenamiento? = null,
) {
    val borrador = remember {
        if (entrenamientoAEditar == null) {
            BorradorDeEntrenamiento()
        } else {
            BorradorDeEntrenamiento(entrenamientoAEditar)
        }
    }
    var nombre by remember { mutableStateOf(borrador.nombre) }
    var calentamiento by remember { mutableStateOf(borrador.calentamiento) }
    var nombreEsquema by remember { mutableStateOf("") }
    var descripcionEsquema by remember { mutableStateOf("") }
    var esquemas by remember { mutableStateOf(borrador.listarEsquemas()) }
    val estaEditando = entrenamientoAEditar != null
    var avisoEsquema by remember { mutableStateOf<String?>(null) }
    var errores by remember { mutableStateOf<List<String>>(emptyList()) }

    fun agregarEsquema() {
        val agregado = borrador.agregarEsquema(nombreEsquema, descripcionEsquema)
        if (agregado) {
            nombreEsquema = ""
            descripcionEsquema = ""
            avisoEsquema = null
        } else {
            avisoEsquema = "El esquema necesita un nombre y no puede repetirse"
        }
        esquemas = borrador.listarEsquemas()
    }

    fun quitarEsquema(esquema: Esquema) {
        borrador.quitarEsquema(esquema)
        esquemas = borrador.listarEsquemas()
    }

    fun guardar() {
        borrador.nombre = nombre
        borrador.calentamiento = calentamiento
        errores = borrador.validar()
        if (errores.isEmpty()) {
            if (estaEditando) {
                RepositorioEntrenamientos.actualizar(borrador.construir())
            } else {
                RepositorioEntrenamientos.agregar(borrador.construir())
            }
            onGuardado()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (estaEditando) "Editar entrenamiento" else "Nuevo entrenamiento") },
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
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del entrenamiento") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = calentamiento,
                onValueChange = { calentamiento = it },
                label = { Text("Calentamiento") },
                minLines = 2,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
            )

            Text(
                text = "ESQUEMAS",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 24.dp, bottom = 4.dp),
            )

            OutlinedTextField(
                value = nombreEsquema,
                onValueChange = { nombreEsquema = it },
                label = { Text("Nombre del esquema") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
            )

            OutlinedTextField(
                value = descripcionEsquema,
                onValueChange = { descripcionEsquema = it },
                label = { Text("Descripción (opcional)") },
                minLines = 2,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
            )

            avisoEsquema?.let { aviso ->
                MensajeAlerta(
                    mensaje = aviso,
                    tipo = TipoMensaje.ERROR,
                    modifier = Modifier.padding(top = 12.dp),
                )
            }

            OutlinedButton(
                onClick = { agregarEsquema() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
            ) {
                Text("Agregar esquema")
            }

            esquemas.forEachIndexed { indice, esquema ->
                FilaEsquemaAgregado(
                    numero = indice + 1,
                    esquema = esquema,
                    onQuitar = { quitarEsquema(esquema) },
                    modifier = Modifier.padding(top = 12.dp),
                )
            }

            if (errores.isNotEmpty()) {
                MensajeAlerta(
                    mensaje = errores.joinToString("\n"),
                    tipo = TipoMensaje.ERROR,
                    modifier = Modifier.padding(top = 24.dp),
                )
            }

            Button(
                onClick = { guardar() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
            ) {
                Text(if (estaEditando) "Guardar cambios" else "Guardar")
            }
        }
    }
}

@Composable
private fun FilaEsquemaAgregado(
    numero: Int,
    esquema: Esquema,
    onQuitar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "$numero. ${esquema.nombre}", style = MaterialTheme.typography.titleSmall)
                if (esquema.descripcion.isNotBlank()) {
                    Text(
                        text = esquema.descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }
            IconButton(onClick = onQuitar) {
                Icon(imageVector = Icons.Filled.Close, contentDescription = "Quitar ${esquema.nombre}")
            }
        }
    }
}
