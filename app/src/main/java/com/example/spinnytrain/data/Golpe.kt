package com.example.spinnytrain.data

import androidx.annotation.DrawableRes
import com.example.spinnytrain.R

data class Golpe(
    val nombre: String,
    val categoria: String,
    val resumen: String,
    val descripcion: String,
    @DrawableRes val imagen: Int,
)

val golpesDemo = listOf(
    Golpe(
        nombre = "Plano de derecho",
        categoria = "Planos",
        resumen = "Ataque base del lado derecho",
        descripcion = "Golpe de ataque que impacta la pelota en el centro de la paleta, por detrás de ella. Pies paralelos, piernas semiflexionadas y cuerpo inclinado hacia adelante; la paleta se adelanta entre 30° y 45° sobre el nivel de la mesa. El golpe se ejecuta de atrás hacia adelante, flexionando el antebrazo con el brazo a unos 90°.",
        imagen = R.drawable.golpe_plano_derecho,
    ),
    Golpe(
        nombre = "Plano de revés",
        categoria = "Planos",
        resumen = "Ataque plano frente al pecho",
        descripcion = "Golpe de ataque plano ejecutado con el brazo en posición de L invertida y la paleta a la altura del pecho, por sobre el nivel de la mesa. El impacto es plano, dirigido desde el pecho hacia adelante, y termina cuando el antebrazo gira y la punta de la paleta apunta al destino.",
        imagen = R.drawable.golpe_plano_reves,
    ),
    Golpe(
        nombre = "Cortado de derecho",
        categoria = "Cortados",
        resumen = "Defensa con efecto de retroceso",
        descripcion = "Golpe defensivo que impacta la pelota por debajo, con la paleta abierta cerca de 45° y próxima a la mesa, generando efecto de retroceso (backspin). Se impacta antes de que la pelota alcance su punto más alto, avanzando el pie derecho, y luego se retoma la posición inicial.",
        imagen = R.drawable.golpe_cortado_derecho,
    ),
    Golpe(
        nombre = "Cortado de revés",
        categoria = "Cortados",
        resumen = "Corte defensivo frente al cuerpo",
        descripcion = "Golpe defensivo de revés que impacta la pelota por debajo, con la paleta abierta frente al cuerpo, generando efecto de retroceso. Se impacta antes de que la pelota llegue a su altura máxima, avanzando el pie derecho, y se retoma la posición inicial.",
        imagen = R.drawable.golpe_cortado_reves,
    ),
    Golpe(
        nombre = "Saque",
        categoria = "Saque",
        resumen = "El golpe que inicia cada punto",
        descripcion = "Golpe que inicia cada punto. La pelota se lanza con la palma extendida, subiendo al menos 16 cm en línea recta, y se golpea para que bote primero en la propia zona de la mesa y luego en la del rival. Según su trayectoria puede ser corto, semi-largo o largo.",
        imagen = R.drawable.golpe_saque,
    ),
    Golpe(
        nombre = "Bloqueo de derecho",
        categoria = "Bloqueos",
        resumen = "Contiene el ataque del rival",
        descripcion = "Golpe defensivo que reduce la velocidad de la pelota y controla su dirección para contener el ataque del rival. Con el pie levemente adelantado y la paleta adelantada entre 30° y 45°, el golpe va de atrás hacia adelante hasta la línea imaginaria de la frente.",
        imagen = R.drawable.golpe_bloqueo_derecho,
    ),
    Golpe(
        nombre = "Bloqueo de revés",
        categoria = "Bloqueos",
        resumen = "Amortigua y controla la dirección",
        descripcion = "Golpe defensivo con el brazo en L invertida y la paleta a la altura del pecho. El antebrazo se mantiene firme para amortiguar el impacto y reducir la velocidad de la pelota, dirigiéndola al destino deseado al girar hacia adelante.",
        imagen = R.drawable.golpe_bloqueo_reves,
    ),
)
