package com.example.spinnytrain.util

import android.media.AudioManager
import android.media.ToneGenerator

fun reproducirSonidoExito() {
    val generadorDeTono = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 100)
    generadorDeTono.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 150)
}
