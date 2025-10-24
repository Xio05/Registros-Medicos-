package com.example.examen_xiomara

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.text.SimpleDateFormat
import java.util.*

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    
    companion object {
        private const val DATABASE_NAME = "control_medico.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "controles_medicos"
        
        private const val COLUMN_ID = "id"
        private const val COLUMN_NOMBRES_APELLIDOS = "nombres_apellidos"
        private const val COLUMN_EDAD = "edad"
        private const val COLUMN_PESO = "peso"
        private const val COLUMN_ALTURA = "altura"
        private const val COLUMN_PRESION_ARTERIAL = "presion_arterial"
        private const val COLUMN_COMENTARIO = "comentario"
        private const val COLUMN_FECHA_HORA = "fecha_hora"
    }
    
    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NOMBRES_APELLIDOS TEXT NOT NULL,
                $COLUMN_EDAD INTEGER NOT NULL,
                $COLUMN_PESO REAL NOT NULL,
                $COLUMN_ALTURA REAL NOT NULL,
                $COLUMN_PRESION_ARTERIAL TEXT NOT NULL,
                $COLUMN_COMENTARIO TEXT,
                $COLUMN_FECHA_HORA TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }
    
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }
    
    fun insertarControl(control: ControlMedico): Long {
        val db = writableDatabase
        val formatter = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        formatter.timeZone = TimeZone.getTimeZone("America/Lima")
        val fechaHoraActual = formatter.format(Date())
        val values = ContentValues().apply {
            put(COLUMN_NOMBRES_APELLIDOS, control.nombresApellidos)
            put(COLUMN_EDAD, control.edad)
            put(COLUMN_PESO, control.peso)
            put(COLUMN_ALTURA, control.altura)
            put(COLUMN_PRESION_ARTERIAL, control.presionArterial)
            put(COLUMN_COMENTARIO, control.comentario)
            put(COLUMN_FECHA_HORA, fechaHoraActual)
        }
        return db.insert(TABLE_NAME, null, values)
    }
    
    fun obtenerTodosLosControles(): List<ControlMedico> {
        val controles = mutableListOf<ControlMedico>()
        val db = readableDatabase
        val cursor = db.query(TABLE_NAME, null, null, null, null, null, "$COLUMN_FECHA_HORA DESC")
        
        cursor.use {
            while (it.moveToNext()) {
                val control = ControlMedico(
                    id = it.getLong(it.getColumnIndexOrThrow(COLUMN_ID)),
                    nombresApellidos = it.getString(it.getColumnIndexOrThrow(COLUMN_NOMBRES_APELLIDOS)),
                    edad = it.getInt(it.getColumnIndexOrThrow(COLUMN_EDAD)),
                    peso = it.getDouble(it.getColumnIndexOrThrow(COLUMN_PESO)),
                    altura = it.getDouble(it.getColumnIndexOrThrow(COLUMN_ALTURA)),
                    presionArterial = it.getString(it.getColumnIndexOrThrow(COLUMN_PRESION_ARTERIAL)),
                    comentario = it.getString(it.getColumnIndexOrThrow(COLUMN_COMENTARIO)),
                    fechaHora = it.getString(it.getColumnIndexOrThrow(COLUMN_FECHA_HORA))
                )
                controles.add(control)
            }
        }
        return controles
    }
    
    fun obtenerControlPorId(id: Long): ControlMedico? {
        val db = readableDatabase
        val cursor = db.query(TABLE_NAME, null, "$COLUMN_ID = ?", arrayOf(id.toString()), null, null, null)
        
        cursor.use {
            if (it.moveToFirst()) {
                return ControlMedico(
                    id = it.getLong(it.getColumnIndexOrThrow(COLUMN_ID)),
                    nombresApellidos = it.getString(it.getColumnIndexOrThrow(COLUMN_NOMBRES_APELLIDOS)),
                    edad = it.getInt(it.getColumnIndexOrThrow(COLUMN_EDAD)),
                    peso = it.getDouble(it.getColumnIndexOrThrow(COLUMN_PESO)),
                    altura = it.getDouble(it.getColumnIndexOrThrow(COLUMN_ALTURA)),
                    presionArterial = it.getString(it.getColumnIndexOrThrow(COLUMN_PRESION_ARTERIAL)),
                    comentario = it.getString(it.getColumnIndexOrThrow(COLUMN_COMENTARIO)),
                    fechaHora = it.getString(it.getColumnIndexOrThrow(COLUMN_FECHA_HORA))
                )
            }
        }
        return null
    }
    
    fun eliminarControl(id: Long): Int {
        val db = writableDatabase
        return db.delete(TABLE_NAME, "$COLUMN_ID = ?", arrayOf(id.toString()))
    }
}