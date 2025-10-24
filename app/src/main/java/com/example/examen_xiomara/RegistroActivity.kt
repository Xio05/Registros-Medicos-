package com.example.examen_xiomara

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistroActivity : AppCompatActivity() {
    private lateinit var dbHelper: DatabaseHelper
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)
        
        dbHelper = DatabaseHelper(this)
        
        findViewById<android.widget.ImageView>(R.id.ivVolver).setOnClickListener {
            finish()
        }
        
        findViewById<Button>(R.id.btnRegistrar).setOnClickListener {
            guardarControl()
        }
    }
    
    private fun guardarControl() {
        val nombre = findViewById<EditText>(R.id.etNombre).text.toString()
        val edad = findViewById<EditText>(R.id.etEdad).text.toString()
        val altura = findViewById<EditText>(R.id.etAltura).text.toString()
        val presion = findViewById<EditText>(R.id.etPresion).text.toString()
        val comentario = findViewById<EditText>(R.id.etComentario).text.toString()
        
        if (nombre.isEmpty() || edad.isEmpty() || altura.isEmpty() || presion.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }
        
        try {
            val control = ControlMedico(
                nombresApellidos = nombre,
                edad = edad.toInt(),
                peso = 70.0, // Peso por defecto
                altura = altura.toDouble(),
                presionArterial = presion,
                comentario = comentario,
                fechaHora = ""
            )
            
            dbHelper.insertarControl(control)
            
            AlertDialog.Builder(this)
                .setTitle("Registro Correcto")
                .setMessage("Su registro del control médico se realizó correctamente")
                .setPositiveButton("Aceptar") { _, _ ->
                    finish()
                }
                .setCancelable(false)
                .show()
        } catch (e: Exception) {
            Toast.makeText(this, "Error en los datos", Toast.LENGTH_SHORT).show()
        }
    }
}