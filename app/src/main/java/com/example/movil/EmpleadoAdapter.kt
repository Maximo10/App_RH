package com.example.movil

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmpleadoAdapter(
    private var empleados: List<Empleado>,
    private val onEliminarClick: (Empleado) -> Unit
) : RecyclerView.Adapter<EmpleadoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.nombre)
        val apellidos: TextView = view.findViewById(R.id.apellidos)
        val edad: TextView = view.findViewById(R.id.edad)
        val departamento: TextView = view.findViewById(R.id.departamento)
        val posicion: TextView = view.findViewById(R.id.posicion)
        val botonEliminar: TextView = view.findViewById(R.id.botonEliminar)
        val botonModificar: TextView = view.findViewById(R.id.botonModificar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(LayoutInflater.from(parent.context)
            .inflate(R.layout.item_empleado, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val empleado = empleados[position]
        holder.nombre.text = empleado.nombre
        holder.apellidos.text = empleado.apellidos
        holder.edad.text = "${empleado.edad} años"
        holder.departamento.text = empleado.departamento
        holder.posicion.text = empleado.posicion

        holder.botonEliminar.setOnClickListener {
            Log.d("BORRAR_EMPLEADO", "ID a borrar = ${empleado.id}")
            onEliminarClick(empleado)
        }

        holder.botonModificar.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, Modificar::class.java)
            intent.putExtra("_id", empleado.id)
            intent.putExtra("nombre", empleado.nombre)
            intent.putExtra("apellidos", empleado.apellidos)
            intent.putExtra("edad", empleado.edad)
            intent.putExtra("departamento", empleado.departamento)
            intent.putExtra("puesto", empleado.posicion)
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = empleados.size

    fun actualizarDatos(nuevos: List<Empleado>) {
        empleados = nuevos
        notifyDataSetChanged()
    }
}
