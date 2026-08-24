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
import com.example.spinnytrain.data.Usuario
import com.example.spinnytrain.data.entrenamientosDemo
import com.example.spinnytrain.data.golpesDemo
import com.example.spinnytrain.ui.entrenamientos.EntrenamientoDetalleScreen
import com.example.spinnytrain.ui.golpes.GolpeDetalleScreen
import com.example.spinnytrain.ui.login.LoginScreen
import com.example.spinnytrain.ui.principal.PantallaPrincipal
import com.example.spinnytrain.ui.recuperar.RecuperarPasswordScreen
import com.example.spinnytrain.ui.registro.RegistroScreen

@Composable
fun SpinnyTrainNavHost() {
    val navController = rememberNavController()
    var usuarioLogueado by remember { mutableStateOf<Usuario?>(null) }

    NavHost(navController = navController, startDestination = Rutas.LOGIN) {
        composable(Rutas.LOGIN) {
            LoginScreen(
                onLoginExitoso = { usuario ->
                    usuarioLogueado = usuario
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
                    onSeleccionarEntrenamiento = { indice ->
                        navController.navigate(Rutas.entrenamientoDetalle(indice))
                    },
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
            arguments = listOf(navArgument("indice") { type = NavType.IntType }),
        ) { backStackEntry ->
            val indice = backStackEntry.arguments?.getInt("indice") ?: 0
            EntrenamientoDetalleScreen(
                entrenamiento = entrenamientosDemo[indice],
                onVolver = { navController.popBackStack() },
            )
        }
    }
}
