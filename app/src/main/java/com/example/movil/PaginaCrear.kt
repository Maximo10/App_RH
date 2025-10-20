package com.example.movil

import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PaginaCrear : AppCompatActivity() {
    private val TAG = "CREAR_EMPLEADO_LOG"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.crear_empleado)

        val nombreCampo = findViewById<EditText>(R.id.nombreCrear)
        val apellidosCampo = findViewById<EditText>(R.id.apellidosCrear)
        val edadCampo = findViewById<EditText>(R.id.edadCrear)
        val departamentoCampo = findViewById<EditText>(R.id.departamentoCrear)
        val posicionCampo = findViewById<EditText>(R.id.posicionCrear)
        val botonCrear = findViewById<Button>(R.id.botonCrearEmpleado)
        val botonVolver = findViewById<Button>(R.id.volver)

        botonVolver.setOnClickListener { finish() }

        botonCrear.setOnClickListener {
            val nombre = nombreCampo.text.toString()
            val apellidos = apellidosCampo.text.toString()
            val edad = edadCampo.text.toString().toIntOrNull() ?: 0
            val departamento = departamentoCampo.text.toString()
            val posicion = posicionCampo.text.toString()

            val nuevoEmpleado = EmpleadoCreacion(nombre, apellidos, edad, departamento, posicion)
            Log.d(TAG, "Creando empleado: $nuevoEmpleado")

            RetrofitClient.instance.crearEmpleado(nuevoEmpleado)
                .enqueue(object : Callback<EmpleadoCreacion> {
                    override fun onResponse(call: Call<EmpleadoCreacion>, response: Response<EmpleadoCreacion>) {
                        Toast.makeText(
                            this@PaginaCrear,
                            if (response.isSuccessful) "Empleado creado" else "Error: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                        if (response.isSuccessful) finish()
                    }

                    override fun onFailure(call: Call<EmpleadoCreacion>, t: Throwable) {
                        Toast.makeText(this@PaginaCrear, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
        }
    }
}
