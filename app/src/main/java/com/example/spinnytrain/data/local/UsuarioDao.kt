package com.example.spinnytrain.data.local

import android.content.ContentValues
import com.example.spinnytrain.data.Usuario
import com.example.spinnytrain.data.hashDeContrasena
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_APELLIDO
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_CONTRASENA_HASH
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_CORREO
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_ID
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_NOMBRE
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.COLUMNA_NOMBRE_USUARIO
import com.example.spinnytrain.data.local.SpinnyTrainDbHelper.Companion.TABLA_USUARIO

/**
 * Operaciones sobre la tabla de usuarios: registrar, autenticar y cambiar la
 * contraseña. Las contraseñas viajan en claro hasta aquí y se comparan ya
 * convertidas en hash, nunca se consultan en texto plano.
 */
class UsuarioDao(private val baseDeDatos: SpinnyTrainDbHelper) {

    fun insertar(
        nombreUsuario: String,
        contrasena: String,
        nombre: String,
        apellido: String,
        correo: String,
    ): Long {
        val valores = ContentValues().apply {
            put(COLUMNA_NOMBRE_USUARIO, nombreUsuario.trim())
            put(COLUMNA_CONTRASENA_HASH, hashDeContrasena(contrasena))
            put(COLUMNA_NOMBRE, nombre.trim())
            put(COLUMNA_APELLIDO, apellido.trim())
            put(COLUMNA_CORREO, correo.trim())
        }
        return baseDeDatos.writableDatabase.insert(TABLA_USUARIO, null, valores)
    }

    fun buscarPorCredenciales(nombreUsuario: String, contrasena: String): Usuario? {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_USUARIO,
            null,
            "$COLUMNA_NOMBRE_USUARIO = ? AND $COLUMNA_CONTRASENA_HASH = ?",
            arrayOf(nombreUsuario.trim(), hashDeContrasena(contrasena)),
            null,
            null,
            null,
        )
        return cursor.use { if (it.moveToFirst()) leerUsuario(it) else null }
    }

    fun buscarPorId(id: Long): Usuario? {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_USUARIO,
            null,
            "$COLUMNA_ID = ?",
            arrayOf(id.toString()),
            null,
            null,
            null,
        )
        return cursor.use { if (it.moveToFirst()) leerUsuario(it) else null }
    }

    fun buscarPorNombreUsuarioOCorreo(texto: String): Usuario? {
        val cursor = baseDeDatos.readableDatabase.query(
            TABLA_USUARIO,
            null,
            "$COLUMNA_NOMBRE_USUARIO = ? OR $COLUMNA_CORREO = ?",
            arrayOf(texto.trim(), texto.trim()),
            null,
            null,
            null,
        )
        return cursor.use { if (it.moveToFirst()) leerUsuario(it) else null }
    }

    fun actualizarContrasena(idUsuario: Long, contrasenaNueva: String): Int {
        val valores = ContentValues().apply {
            put(COLUMNA_CONTRASENA_HASH, hashDeContrasena(contrasenaNueva))
        }
        return baseDeDatos.writableDatabase.update(
            TABLA_USUARIO,
            valores,
            "$COLUMNA_ID = ?",
            arrayOf(idUsuario.toString()),
        )
    }

    private fun leerUsuario(cursor: android.database.Cursor) = Usuario(
        id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMNA_ID)),
        nombreUsuario = cursor.getString(cursor.getColumnIndexOrThrow(COLUMNA_NOMBRE_USUARIO)),
        nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMNA_NOMBRE)),
        apellido = cursor.getString(cursor.getColumnIndexOrThrow(COLUMNA_APELLIDO)),
        correo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMNA_CORREO)),
    )
}
