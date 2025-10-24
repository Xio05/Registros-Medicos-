package com.example.examen_xiomara

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: ControlMedicoAdapter
    private lateinit var dbHelper: DatabaseHelper
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        dbHelper = DatabaseHelper(this)
        
        // Agregar registro con hora actual de Lima
        val controles = dbHelper.obtenerTodosLosControles()
        if (controles.isEmpty()) {
            val controlPrueba = ControlMedico(
                nombresApellidos = "Diana Vera Ventura",
                edad = 32,
                peso = 65.0,
                altura = 1.70,
                presionArterial = "120/80 mm Hg",
                comentario = "Control con hora actual de Lima",
                fechaHora = ""
            )
            dbHelper.insertarControl(controlPrueba)
        }
        
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        adapter = ControlMedicoAdapter(emptyList()) { control ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("control_id", control.id)
            startActivity(intent)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
        
        findViewById<android.widget.ImageView>(R.id.ivVolver).setOnClickListener {
            finish()
        }
        
        findViewById<TextView>(R.id.tvAgregar).setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
        
        loadData()
    }
    
    override fun onResume() {
        super.onResume()
        loadData()
    }
    
    private fun loadData() {
        adapter.updateData(dbHelper.obtenerTodosLosControles())
    }
}