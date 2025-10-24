package com.example.examen_xiomara

data class ControlMedico(
    val id: Long = 0,
    val nombresApellidos: String,
    val edad: Int,
    val peso: Double,
    val altura: Double,
    val presionArterial: String,
    val comentario: String,
    val fechaHora: String
) {
    val imc: Double
        get() = peso / (altura * altura)
    
    val clasificacionIMC: String
        get() = when {
            imc < 18.5 -> "Bajo peso"
            imc <= 24.9 -> "Peso normal"
            imc <= 29.9 -> "Sobrepeso"
            else -> "Obesidad"
        }
}