package com.example.spinnytrain.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.spinnytrain.R
import com.example.spinnytrain.data.RepositorioEntrenamientos
import com.example.spinnytrain.data.Usuario

private data class PestanaPrincipal(
    val etiqueta: String,
    val titulo: String,
    val descripcion: String,
)

private const val INDICE_INICIO = 0
private const val INDICE_GOLPES = 1
private const val INDICE_ENTRENAMIENTOS = 2
private const val INDICE_PERFIL = 3

private val pestanas = listOf(
    PestanaPrincipal("Inicio", "Inicio", "Inicio"),
    PestanaPrincipal("Golpes", "Golpes", "Catálogo de golpes básicos"),
    PestanaPrincipal("Entrenar", "Entrenamientos", "Lista de entrenamientos"),
    PestanaPrincipal("Perfil", "Perfil", "Perfil del usuario"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal(
    usuario: Usuario,
    onSeleccionarGolpe: (Int) -> Unit,
    onSeleccionarEntrenamiento: (Long) -> Unit,
    onCrearEntrenamiento: () -> Unit,
    onCerrarSesion: () -> Unit,
) {
    var pestanaSeleccionada by remember { mutableIntStateOf(INDICE_INICIO) }

    LaunchedEffect(usuario.id) {
        RepositorioEntrenamientos.refrescar(usuario.id)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { TituloConLogo(pestanas[pestanaSeleccionada].titulo) },
            )
        },
        bottomBar = {
            NavigationBar {
                pestanas.forEachIndexed { indice, pestana ->
                    NavigationBarItem(
                        selected = pestanaSeleccionada == indice,
                        onClick = { pestanaSeleccionada = indice },
                        icon = { IconoPestana(indice, pestana.descripcion) },
                        label = { Text(pestana.etiqueta) },
                    )
                }
            }
        },
    ) { paddingInterno ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno),
        ) {
            when (pestanaSeleccionada) {
                INDICE_INICIO -> InicioScreen(
                    usuario = usuario,
                    onIrAGolpes = { pestanaSeleccionada = INDICE_GOLPES },
                    onIrAEntrenamientos = { pestanaSeleccionada = INDICE_ENTRENAMIENTOS },
                )
                INDICE_GOLPES -> GolpesScreen(onSeleccionarGolpe = onSeleccionarGolpe)
                INDICE_ENTRENAMIENTOS -> EntrenamientosScreen(
                    onSeleccionarEntrenamiento = onSeleccionarEntrenamiento,
                    onCrearEntrenamiento = onCrearEntrenamiento,
                )
                else -> PerfilScreen(usuario = usuario, onCerrarSesion = onCerrarSesion)
            }
        }
    }
}

@Composable
private fun TituloConLogo(titulo: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(R.drawable.logo_spinny_train),
            contentDescription = "Logo de Spinny Train",
            modifier = Modifier.size(32.dp),
        )
        Text(text = titulo, modifier = Modifier.padding(start = 12.dp))
    }
}

@Composable
private fun IconoPestana(indice: Int, descripcion: String) {
    when (indice) {
        INDICE_INICIO -> Icon(imageVector = Icons.Filled.Home, contentDescription = descripcion)
        INDICE_GOLPES -> Icon(imageVector = Icons.Filled.Star, contentDescription = descripcion)
        INDICE_ENTRENAMIENTOS -> Icon(imageVector = Icons.AutoMirrored.Filled.List, contentDescription = descripcion)
        else -> Icon(imageVector = Icons.Filled.Person, contentDescription = descripcion)
    }
}
