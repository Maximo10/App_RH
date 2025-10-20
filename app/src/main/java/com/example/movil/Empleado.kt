//archivo empleados.kt
package com.example.movil
import android.os.Parcelable
data class Empleado(
    val id: String?,
    val nombre: String,
    val apellidos: String,
    val edad: Int,
    val departamento: String,
    val posicion: String
)

data class EmpleadoCreacion(
    val nombre: String,
    val apellidos: String,
    val edad: Int,
    val departamento: String,
    val posicion: String
)

