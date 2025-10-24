package com.example.examen_xiomara

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    private lateinit var dbHelper: DatabaseHelper
    private var controlId: Long = -1
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)
        
        dbHelper = DatabaseHelper(this)
        controlId = intent.getLongExtra("control_id", -1)
        
        if (controlId != -1L) {
            val control = dbHelper.obtenerControlPorId(controlId)
            control?.let { mostrarDetalle(it) }
        }
        
        findViewById<android.widget.ImageView>(R.id.ivVolverDetalle).setOnClickListener {
            finish()
        }
        
        findViewById<Button>(R.id.btnEliminar).setOnClickListener {
            eliminarRegistro()
        }
    }
    
    private fun eliminarRegistro() {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Registro")
            .setMessage("¿Está seguro de eliminar este registro?")
            .setPositiveButton("Eliminar") { _, _ ->
                dbHelper.eliminarControl(controlId)
                finish()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
    
    private fun mostrarDetalle(control: ControlMedico) {
        val fechaHora = control.fechaHora.split(" ")
        
        findViewById<TextView>(R.id.tvFechaDetalle).text = "Fecha: ${fechaHora[0]}"
        findViewById<TextView>(R.id.tvHoraDetalle).text = "Hora: ${fechaHora[1]}"
        findViewById<TextView>(R.id.tvNombreDetalle).text = control.nombresApellidos
        findViewById<TextView>(R.id.tvEdadDetalle).text = "${control.edad} años"
        findViewById<TextView>(R.id.tvAlturaDetalle).text = "${control.altura} m"
        findViewById<TextView>(R.id.tvPresionDetalle).text = control.presionArterial
        findViewById<TextView>(R.id.tvComentarioDetalle).text = control.comentario
        findViewById<TextView>(R.id.tvImcDetalle).text = control.clasificacionIMC
    }
}