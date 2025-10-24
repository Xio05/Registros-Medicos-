package com.example.examen_xiomara

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ControlMedicoAdapter(
    private var controles: List<ControlMedico>,
    private val onItemClick: (ControlMedico) -> Unit
) : RecyclerView.Adapter<ControlMedicoAdapter.ViewHolder>() {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view)
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_control_medico, parent, false))
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val control = controles[position]
        val fechaHora = control.fechaHora.split(" ")
        
        holder.itemView.apply {
            findViewById<TextView>(R.id.tvFecha).text = "Fecha: ${fechaHora[0]}"
            findViewById<TextView>(R.id.tvHora).text = "Hora: ${fechaHora[1]}"
            findViewById<TextView>(R.id.tvNombre).text = control.nombresApellidos
            findViewById<TextView>(R.id.tvEdad).text = "${control.edad} años"
            findViewById<TextView>(R.id.tvAltura).text = "${control.altura} m"
            findViewById<TextView>(R.id.tvPresion).text = control.presionArterial
            findViewById<TextView>(R.id.tvComentario).text = control.comentario
            setOnClickListener { onItemClick(control) }
        }
    }
    
    override fun getItemCount() = controles.size
    
    fun updateData(newControles: List<ControlMedico>) {
        controles = newControles
        notifyDataSetChanged()
    }
}