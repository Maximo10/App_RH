package com.example.movil

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Modificar : AppCompatActivity() {
    private lateinit var nombreModificar: EditText
    private lateinit var apellidosModificar: EditText
    private lateinit var edadModificar: EditText
    private lateinit var departamentoModificar: EditText
    private lateinit var posicionModificar: EditText
    private lateinit var botonActualizar: Button
    private lateinit var botonVolver: Button

    private var idEmpleado: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.modificar_empleado)

        nombreModificar = findViewById(R.id.nombreModificar)
        apellidosModificar = findViewById(R.id.apellidosModificar)
        edadModificar = findViewById(R.id.edadModificar)
        departamentoModificar = findViewById(R.id.departamentoModificar)
        posicionModificar = findViewById(R.id.posicionModificar)
        botonActualizar = findViewById(R.id.botonModificar)
        botonVolver = findViewById(R.id.botonVolver)


        // Obtener datos del Intent
        idEmpleado = intent.getStringExtra("_id")
        val nombre = intent.getStringExtra("nombre")
        val apellidos = intent.getStringExtra("apellidos")
        val edad = intent.getIntExtra("edad", 0)
        val departamento = intent.getStringExtra("departamento")
        val posicion = intent.getStringExtra("posicion")

        // Mostrar en pantalla
        nombreModificar.setText(nombre)
        apellidosModificar.setText(apellidos)
        edadModificar.setText(edad.toString())
        departamentoModificar.setText(departamento)
        posicionModificar.setText(posicion)

        // Botón volver
        botonVolver.setOnClickListener { finish() }

        // Botón actualizar
        botonActualizar.setOnClickListener {
            val nuevoNombre = nombreModificar.text.toString()
            val nuevosApellidos = apellidosModificar.text.toString()
            val nuevaEdad = edadModificar.text.toString().toIntOrNull() ?: 0
            val nuevoDepartamento = departamentoModificar.text.toString()
            val nuevoPosicion = posicionModificar.text.toString()

            val empleadoActualizado = EmpleadoCreacion(
                nuevoNombre,
                nuevosApellidos,
                nuevaEdad,
                nuevoDepartamento,
                nuevoPosicion
            )

            if (idEmpleado != null) {
                RetrofitClient.instance.actualizarEmpleado(idEmpleado!!, empleadoActualizado)
                    .enqueue(object : Callback<EmpleadoCreacion> {
                        override fun onResponse(
                            call: Call<EmpleadoCreacion>,
                            response: Response<EmpleadoCreacion>
                        ) {
                            if (response.isSuccessful) {
                                Toast.makeText(this@Modificar, "Empleado actualizado", Toast.LENGTH_SHORT).show()
                                finish()
                            } else {
                                Toast.makeText(this@Modificar, "Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                            }
                        }

                        override fun onFailure(call: Call<EmpleadoCreacion>, t: Throwable) {
                            Toast.makeText(this@Modificar, "Error de red: ${t.message}", Toast.LENGTH_SHORT).show()
                        }
                    })
            } else {
                Toast.makeText(this, "Error: ID del empleado no encontrado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}