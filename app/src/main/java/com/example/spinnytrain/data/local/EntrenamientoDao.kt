package com.example.spinnytrain.data.local

import android.content.ContentValues
import android.database.Cursor
import com.example.spinnytrain.data.Calentamiento
import com.example.spinnytrain.data.Entrenamiento
import com.example.spinnytrain.data.Esquema
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_CALENTAMIENTO
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_DESCRIPCION
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_ENTRENAMIENTO_ID
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_ID
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_MINUTOS_CALENTAMIENTO
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_NOMBRE
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_ORDEN
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_USUARIO_ID
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.TABLA_ENTRENAMIENTO
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.TABLA_ESQUEMA

/**
 * CRUD de entrenamientos y de sus esquemas. Al listar se devuelven primero los del
 * club y después los que creó el usuario. Al actualizar se reemplazan todos los
 * esquemas del entrenamiento, que es más simple que ir comparando cuáles cambiaron
 * y deja la numeración siempre consistente.
 */
class EntrenamientoDao(private val baseDeDatos: SpinnyTrainDbHelper) {

    fun listar(idUsuario: Long): List<Entrenamiento> {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_ENTRENAMIENTO,
            null,
            "$COLUMNA_USUARIO_ID IS NULL OR $COLUMNA_USUARIO_ID = ?",
            arrayOf(idUsuario.toString()),
            null,
            null,
            "$COLUMNA_USUARIO_ID IS NOT NULL, $COLUMNA_ID",
        )
        return cursor.use { filas ->
            buildList {
                while (filas.moveToNext()) {
                    add(leerEntrenamiento(filas))
                }
            }
        }
    }

    fun obtener(idEntrenamiento: Long): Entrenamiento? {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_ENTRENAMIENTO,
            null,
            "$COLUMNA_ID = ?",
            arrayOf(idEntrenamiento.toString()),
            null,
            null,
            null,
        )
        return cursor.use { if (it.moveToFirst()) leerEntrenamiento(it) else null }
    }

    fun insertar(entrenamiento: Entrenamiento, idUsuario: Long): Long {
        val base = baseDeDatos.writableDatabase
        val valores = ContentValues().apply {
            put(COLUMNA_NOMBRE, entrenamiento.nombre)
            put(COLUMNA_CALENTAMIENTO, entrenamiento.calentamiento.descripcion)
            put(COLUMNA_MINUTOS_CALENTAMIENTO, entrenamiento.calentamiento.duracion(0))
            put(COLUMNA_USUARIO_ID, idUsuario)
        }
        val idEntrenamiento = base.insert(TABLA_ENTRENAMIENTO, null, valores)
        insertarEsquemas(idEntrenamiento, entrenamiento.esquemas)
        return idEntrenamiento
    }

    fun actualizar(entrenamiento: Entrenamiento): Int {
        val base = baseDeDatos.writableDatabase
        val valores = ContentValues().apply {
            put(COLUMNA_NOMBRE, entrenamiento.nombre)
            put(COLUMNA_CALENTAMIENTO, entrenamiento.calentamiento.descripcion)
            put(COLUMNA_MINUTOS_CALENTAMIENTO, entrenamiento.calentamiento.duracion(0))
        }
        val filasAfectadas = base.update(
            TABLA_ENTRENAMIENTO,
            valores,
            "$COLUMNA_ID = ?",
            arrayOf(entrenamiento.id.toString()),
        )
        base.delete(TABLA_ESQUEMA, "$COLUMNA_ENTRENAMIENTO_ID = ?", arrayOf(entrenamiento.id.toString()))
        insertarEsquemas(entrenamiento.id, entrenamiento.esquemas)
        return filasAfectadas
    }

    fun eliminar(idEntrenamiento: Long): Int = baseDeDatos.writableDatabase.delete(
        TABLA_ENTRENAMIENTO,
        "$COLUMNA_ID = ?",
        arrayOf(idEntrenamiento.toString()),
    )

    private fun insertarEsquemas(idEntrenamiento: Long, esquemas: List<Esquema>) {
        val base = baseDeDatos.writableDatabase
        esquemas.forEachIndexed { orden, esquema ->
            val valores = ContentValues().apply {
                put(COLUMNA_ENTRENAMIENTO_ID, idEntrenamiento)
                put(COLUMNA_ORDEN, orden)
                put(COLUMNA_NOMBRE, esquema.nombre)
                put(COLUMNA_DESCRIPCION, esquema.descripcion)
            }
            base.insert(TABLA_ESQUEMA, null, valores)
        }
    }

    private fun leerEsquemas(idEntrenamiento: Long): List<Esquema> {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_ESQUEMA,
            null,
            "$COLUMNA_ENTRENAMIENTO_ID = ?",
            arrayOf(idEntrenamiento.toString()),
            null,
            null,
            COLUMNA_ORDEN,
        )
        return cursor.use { filas ->
            buildList {
                while (filas.moveToNext()) {
                    add(
                        Esquema(
                            filas.getString(filas.getColumnIndexOrThrow(COLUMNA_NOMBRE)),
                            filas.getString(filas.getColumnIndexOrThrow(COLUMNA_DESCRIPCION)),
                        ),
                    )
                }
            }
        }
    }

    private fun leerEntrenamiento(cursor: Cursor): Entrenamiento {
        val id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMNA_ID))
        val columnaUsuario = cursor.getColumnIndexOrThrow(COLUMNA_USUARIO_ID)
        return Entrenamiento(
            nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMNA_NOMBRE)),
            calentamiento = Calentamiento(
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMNA_CALENTAMIENTO)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMNA_MINUTOS_CALENTAMIENTO)),
            ),
            esquemas = leerEsquemas(id),
            id = id,
            usuarioId = if (cursor.isNull(columnaUsuario)) null else cursor.getLong(columnaUsuario),
        )
    }
}
