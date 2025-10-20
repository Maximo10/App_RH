package com.example.movil

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.widget.Button
import androidx.activity.enableEdgeToEdge


class MainActivity : AppCompatActivity() {

    private lateinit var adaptadorEmpleados: EmpleadoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        enableEdgeToEdge()

        findViewById<Button>(R.id.botonCrear).setOnClickListener {
            startActivity(Intent(this, PaginaCrear::class.java))
        }

        adaptadorEmpleados = EmpleadoAdapter(emptyList()) { empleado ->
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Confirmar eliminación")
                .setMessage("¿Deseas borrar la ficha de ${empleado.nombre} ${empleado.apellidos}?")
                .setPositiveButton("Sí") { dialog, _ ->
                    borrarEmpleado(empleado.id!!)
                    dialog.dismiss()
                }
                .setNegativeButton("No") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }

        findViewById<RecyclerView>(R.id.listaDeUsuarios).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = adaptadorEmpleados
        }

        cargarEmpleados()
    }

    override fun onResume() {
        super.onResume()
        cargarEmpleados()
    }

    private fun cargarEmpleados() {
        RetrofitClient.instance.getEmpleados().enqueue(object : Callback<List<Empleado>> {
            override fun onResponse(call: Call<List<Empleado>>, response: Response<List<Empleado>>) {
                val empleados = response.body().orEmpty()

                for (empleado in empleados) {
                    Log.d("Carga de empleados",
                        "id=${empleado.id}, " +
                                "nombre=${empleado.nombre} ${empleado.apellidos}, " +
                                "edad=${empleado.edad}, " +
                                "departamento=${empleado.departamento}, " +
                                "posicion=${empleado.posicion}"
                    )
                }

                if (empleados.isNotEmpty()) adaptadorEmpleados.actualizarDatos(empleados)
                else Toast.makeText(this@MainActivity, "No se encontraron empleados.", Toast.LENGTH_SHORT).show()
            }

            override fun onFailure(call: Call<List<Empleado>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error de red: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun borrarEmpleado(id: String) {
        RetrofitClient.instance.borrarEmpleado(id).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "Empleado eliminado", Toast.LENGTH_SHORT).show()
                    cargarEmpleados()
                } else {
                    Toast.makeText(this@MainActivity, "Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error de red: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}