package com.example.spinnytrain.data.local

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import com.example.spinnytrain.data.Perfil
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_GOLPE
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_MANO_HABIL
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_NIVEL
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_USUARIO_ID
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.TABLA_GOLPE_DOMINADO
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.TABLA_PERFIL

/**
 * Preferencias deportivas del jugador: nivel, mano hábil y golpes que ya domina.
 * El perfil se guarda con REPLACE para que la misma llamada sirva tanto la primera
 * vez como en las siguientes, y los golpes dominados se marcan y desmarcan uno a uno.
 */
class PerfilDao(private val baseDeDatos: SpinnyTrainDbHelper) {

    fun obtener(idUsuario: Long): Perfil? {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_PERFIL,
            null,
            "$COLUMNA_USUARIO_ID = ?",
            arrayOf(idUsuario.toString()),
            null,
            null,
            null,
        )
        return cursor.use {
            if (it.moveToFirst()) {
                Perfil(
                    nivel = it.getString(it.getColumnIndexOrThrow(COLUMNA_NIVEL)),
                    manoHabil = it.getString(it.getColumnIndexOrThrow(COLUMNA_MANO_HABIL)),
                )
            } else {
                null
            }
        }
    }

    fun guardar(idUsuario: Long, perfil: Perfil) {
        val valores = ContentValues().apply {
            put(COLUMNA_USUARIO_ID, idUsuario)
            put(COLUMNA_NIVEL, perfil.nivel)
            put(COLUMNA_MANO_HABIL, perfil.manoHabil)
        }
        baseDeDatos.writableDatabase.insertWithOnConflict(
            TABLA_PERFIL,
            null,
            valores,
            SQLiteDatabase.CONFLICT_REPLACE,
        )
    }

    fun golpesDominados(idUsuario: Long): Set<String> {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_GOLPE_DOMINADO,
            arrayOf(COLUMNA_GOLPE),
            "$COLUMNA_USUARIO_ID = ?",
            arrayOf(idUsuario.toString()),
            null,
            null,
            null,
        )
        return cursor.use { filas ->
            buildSet {
                while (filas.moveToNext()) {
                    add(filas.getString(filas.getColumnIndexOrThrow(COLUMNA_GOLPE)))
                }
            }
        }
    }

    fun cambiarGolpeDominado(idUsuario: Long, golpe: String, dominado: Boolean) {
        val base = baseDeDatos.writableDatabase
        if (dominado) {
            val valores = ContentValues().apply {
                put(COLUMNA_USUARIO_ID, idUsuario)
                put(COLUMNA_GOLPE, golpe)
            }
            base.insertWithOnConflict(TABLA_GOLPE_DOMINADO, null, valores, SQLiteDatabase.CONFLICT_IGNORE)
        } else {
            base.delete(
                TABLA_GOLPE_DOMINADO,
                "$COLUMNA_USUARIO_ID = ? AND $COLUMNA_GOLPE = ?",
                arrayOf(idUsuario.toString(), golpe),
            )
        }
    }
}
