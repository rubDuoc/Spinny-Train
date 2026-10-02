package com.example.spinnytrain.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.spinnytrain.data.entrenamientosDemo
import com.example.spinnytrain.data.hashDeContrasena
import com.example.spinnytrain.data.usuariosDemo

/**
 * Base de datos local de la aplicación, en SQLite. Crea las cinco tablas y, la
 * primera vez que se abre, siembra los cinco usuarios y los dos entrenamientos del
 * club. Los entrenamientos del club se guardan con usuario_id nulo: así se
 * distinguen de los que crea cada jugador, que son los únicos editables.
 */
class SpinnyTrainDbHelper(context: Context) :
    SQLiteOpenHelper(context, NOMBRE_BASE, null, VERSION_BASE) {

    override fun onCreate(base: SQLiteDatabase) {
        base.execSQL(
            """
            CREATE TABLE $TABLA_USUARIO (
                $COLUMNA_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMNA_NOMBRE_USUARIO TEXT NOT NULL UNIQUE,
                $COLUMNA_CONTRASENA_HASH TEXT NOT NULL,
                $COLUMNA_NOMBRE TEXT NOT NULL,
                $COLUMNA_APELLIDO TEXT NOT NULL,
                $COLUMNA_CORREO TEXT NOT NULL
            )
            """.trimIndent(),
        )

        base.execSQL(
            """
            CREATE TABLE $TABLA_ENTRENAMIENTO (
                $COLUMNA_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMNA_NOMBRE TEXT NOT NULL,
                $COLUMNA_CALENTAMIENTO TEXT NOT NULL,
                $COLUMNA_MINUTOS_CALENTAMIENTO INTEGER NOT NULL,
                $COLUMNA_USUARIO_ID INTEGER
            )
            """.trimIndent(),
        )

        base.execSQL(
            """
            CREATE TABLE $TABLA_ESQUEMA (
                $COLUMNA_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMNA_ENTRENAMIENTO_ID INTEGER NOT NULL,
                $COLUMNA_ORDEN INTEGER NOT NULL,
                $COLUMNA_NOMBRE TEXT NOT NULL,
                $COLUMNA_DESCRIPCION TEXT NOT NULL,
                FOREIGN KEY ($COLUMNA_ENTRENAMIENTO_ID)
                    REFERENCES $TABLA_ENTRENAMIENTO($COLUMNA_ID) ON DELETE CASCADE
            )
            """.trimIndent(),
        )

        base.execSQL(
            """
            CREATE TABLE $TABLA_PERFIL (
                $COLUMNA_USUARIO_ID INTEGER PRIMARY KEY,
                $COLUMNA_NIVEL TEXT NOT NULL,
                $COLUMNA_MANO_HABIL TEXT NOT NULL
            )
            """.trimIndent(),
        )

        base.execSQL(
            """
            CREATE TABLE $TABLA_GOLPE_DOMINADO (
                $COLUMNA_USUARIO_ID INTEGER NOT NULL,
                $COLUMNA_GOLPE TEXT NOT NULL,
                PRIMARY KEY ($COLUMNA_USUARIO_ID, $COLUMNA_GOLPE)
            )
            """.trimIndent(),
        )

        sembrarUsuarios(base)
        sembrarEntrenamientosDelClub(base)
    }

    override fun onUpgrade(base: SQLiteDatabase, versionAnterior: Int, versionNueva: Int) {
        listOf(
            TABLA_GOLPE_DOMINADO,
            TABLA_PERFIL,
            TABLA_ESQUEMA,
            TABLA_ENTRENAMIENTO,
            TABLA_USUARIO,
        ).forEach { tabla -> base.execSQL("DROP TABLE IF EXISTS $tabla") }
        onCreate(base)
    }

    override fun onConfigure(base: SQLiteDatabase) {
        super.onConfigure(base)
        base.setForeignKeyConstraintsEnabled(true)
    }

    private fun sembrarUsuarios(base: SQLiteDatabase) {
        usuariosDemo.forEach { usuario ->
            val valores = ContentValues().apply {
                put(COLUMNA_NOMBRE_USUARIO, usuario.nombreUsuario)
                put(COLUMNA_CONTRASENA_HASH, hashDeContrasena(usuario.contrasena))
                put(COLUMNA_NOMBRE, usuario.nombre)
                put(COLUMNA_APELLIDO, usuario.apellido)
                put(COLUMNA_CORREO, usuario.correo)
            }
            base.insert(TABLA_USUARIO, null, valores)
        }
    }

    private fun sembrarEntrenamientosDelClub(base: SQLiteDatabase) {
        entrenamientosDemo.forEach { entrenamiento ->
            val valores = ContentValues().apply {
                put(COLUMNA_NOMBRE, entrenamiento.nombre)
                put(COLUMNA_CALENTAMIENTO, entrenamiento.calentamiento.descripcion)
                put(COLUMNA_MINUTOS_CALENTAMIENTO, entrenamiento.calentamiento.duracion(0))
                putNull(COLUMNA_USUARIO_ID)
            }
            val idEntrenamiento = base.insert(TABLA_ENTRENAMIENTO, null, valores)

            entrenamiento.esquemas.forEachIndexed { orden, esquema ->
                val valoresEsquema = ContentValues().apply {
                    put(COLUMNA_ENTRENAMIENTO_ID, idEntrenamiento)
                    put(COLUMNA_ORDEN, orden)
                    put(COLUMNA_NOMBRE, esquema.nombre)
                    put(COLUMNA_DESCRIPCION, esquema.descripcion)
                }
                base.insert(TABLA_ESQUEMA, null, valoresEsquema)
            }
        }
    }

    companion object {
        const val NOMBRE_BASE = "spinnytrain.db"
        const val VERSION_BASE = 1

        const val TABLA_USUARIO = "usuario"
        const val TABLA_ENTRENAMIENTO = "entrenamiento"
        const val TABLA_ESQUEMA = "esquema"
        const val TABLA_PERFIL = "perfil"
        const val TABLA_GOLPE_DOMINADO = "golpe_dominado"

        const val COLUMNA_ID = "id"
        const val COLUMNA_NOMBRE_USUARIO = "nombre_usuario"
        const val COLUMNA_CONTRASENA_HASH = "contrasena_hash"
        const val COLUMNA_NOMBRE = "nombre"
        const val COLUMNA_APELLIDO = "apellido"
        const val COLUMNA_CORREO = "correo"
        const val COLUMNA_CALENTAMIENTO = "calentamiento"
        const val COLUMNA_MINUTOS_CALENTAMIENTO = "minutos_calentamiento"
        const val COLUMNA_USUARIO_ID = "usuario_id"
        const val COLUMNA_ENTRENAMIENTO_ID = "entrenamiento_id"
        const val COLUMNA_ORDEN = "orden"
        const val COLUMNA_DESCRIPCION = "descripcion"
        const val COLUMNA_NIVEL = "nivel"
        const val COLUMNA_MANO_HABIL = "mano_habil"
        const val COLUMNA_GOLPE = "golpe"
    }
}
