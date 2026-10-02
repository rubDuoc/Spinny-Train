package com.example.spinnytrain

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.spinnytrain.data.local.BaseDeDatos
import com.example.spinnytrain.data.local.SesionUsuario
import com.example.spinnytrain.navigation.SpinnyTrainNavHost
import com.example.spinnytrain.ui.theme.SpinnyTrainTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        BaseDeDatos.iniciar(this)
        SesionUsuario.iniciar(this)
        enableEdgeToEdge()
        setContent {
            SpinnyTrainTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    SpinnyTrainNavHost()
                }
            }
        }
    }
}
