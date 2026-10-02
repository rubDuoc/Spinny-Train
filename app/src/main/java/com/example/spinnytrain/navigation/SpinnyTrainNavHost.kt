package com.example.spinnytrain.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.spinnytrain.data.RepositorioEntrenamientos
import com.example.spinnytrain.data.local.BaseDeDatos
import com.example.spinnytrain.data.local.SesionUsuario
import com.example.spinnytrain.data.Usuario
import com.example.spinnytrain.data.golpesDemo
import com.example.spinnytrain.ui.screens.CrearEntrenamientoScreen
import com.example.spinnytrain.ui.screens.EntrenamientoDetalleScreen
import com.example.spinnytrain.ui.screens.GolpeDetalleScreen
import com.example.spinnytrain.ui.screens.LoginScreen
import com.example.spinnytrain.ui.screens.PantallaPrincipal
import com.example.spinnytrain.ui.screens.PlanificarSesionScreen
import com.example.spinnytrain.ui.screens.RecuperarPasswordScreen
import com.example.spinnytrain.ui.screens.RegistroScreen

@Composable
fun SpinnyTrainNavHost() {
    val navController = rememberNavController()
    val usuarioDeLaSesion = remember {
        SesionUsuario.idGuardado()?.let { id -> BaseDeDatos.usuarios.buscarPorId(id) }
    }
    var usuarioLogueado by remember { mutableStateOf(usuarioDeLaSesion) }
    val destinoInicial = if (usuarioDeLaSesion == null) Rutas.LOGIN else Rutas.PRINCIPAL

    NavHost(navController = navController, startDestination = destinoInicial) {
        composable(Rutas.LOGIN) {
            LoginScreen(
                onLoginExitoso = { usuario ->
                    usuarioLogueado = usuario
                    SesionUsuario.guardar(usuario.id)
                    navController.navigate(Rutas.PRINCIPAL) {
                        popUpTo(Rutas.LOGIN) { inclusive = true }
                    }
                },
                onIrARegistro = { navController.navigate(Rutas.REGISTRO) },
                onIrARecuperar = { navController.navigate(Rutas.RECUPERAR) },
            )
        }

        composable(Rutas.REGISTRO) {
            RegistroScreen(onIrALogin = { navController.popBackStack() })
        }

        composable(Rutas.RECUPERAR) {
            RecuperarPasswordScreen(onIrALogin = { navController.popBackStack() })
        }

        composable(Rutas.PRINCIPAL) {
            usuarioLogueado?.let { usuario ->
                PantallaPrincipal(
                    usuario = usuario,
                    onSeleccionarGolpe = { indice ->
                        navController.navigate(Rutas.golpeDetalle(indice))
                    },
                    onSeleccionarEntrenamiento = { id ->
                        navController.navigate(Rutas.entrenamientoDetalle(id))
                    },
                    onCrearEntrenamiento = { navController.navigate(Rutas.CREAR_ENTRENAMIENTO) },
                    onCerrarSesion = {
                        SesionUsuario.cerrar()
                        usuarioLogueado = null
                        navController.navigate(Rutas.LOGIN) {
                            popUpTo(Rutas.PRINCIPAL) { inclusive = true }
                        }
                    },
                )
            }
        }

        composable(Rutas.CREAR_ENTRENAMIENTO) {
            CrearEntrenamientoScreen(
                onGuardado = { navController.popBackStack() },
                onVolver = { navController.popBackStack() },
            )
        }

        composable(
            route = Rutas.EDITAR_ENTRENAMIENTO,
            arguments = listOf(navArgument("id") { type = NavType.LongType }),
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            RepositorioEntrenamientos.obtener(id)?.let { entrenamiento ->
                CrearEntrenamientoScreen(
                    onGuardado = { navController.popBackStack() },
                    onVolver = { navController.popBackStack() },
                    entrenamientoAEditar = entrenamiento,
                )
            }
        }

        composable(
            route = Rutas.GOLPE_DETALLE,
            arguments = listOf(navArgument("indice") { type = NavType.IntType }),
        ) { backStackEntry ->
            val indice = backStackEntry.arguments?.getInt("indice") ?: 0
            GolpeDetalleScreen(
                golpe = golpesDemo[indice],
                onVolver = { navController.popBackStack() },
            )
        }

        composable(
            route = Rutas.ENTRENAMIENTO_DETALLE,
            arguments = listOf(navArgument("id") { type = NavType.LongType }),
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            RepositorioEntrenamientos.obtener(id)?.let { entrenamiento ->
                EntrenamientoDetalleScreen(
                    entrenamiento = entrenamiento,
                    onVolver = { navController.popBackStack() },
                    onPlanificar = { navController.navigate(Rutas.planificarSesion(id)) },
                    onEditar = { navController.navigate(Rutas.editarEntrenamiento(id)) },
                    onEliminado = { navController.popBackStack() },
                )
            }
        }

        composable(
            route = Rutas.PLANIFICAR_SESION,
            arguments = listOf(navArgument("id") { type = NavType.LongType }),
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            RepositorioEntrenamientos.obtener(id)?.let { entrenamiento ->
                PlanificarSesionScreen(
                    entrenamiento = entrenamiento,
                    onVolver = { navController.popBackStack() },
                )
            }
        }
    }
}
