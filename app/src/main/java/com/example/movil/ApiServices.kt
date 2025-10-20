package com.example.movil

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiServices {

    @GET("usuarios")
    fun getEmpleados(): Call<List<Empleado>>

    @POST("crear")
    fun crearEmpleado(
        @Body empleado: EmpleadoCreacion
    ): Call<EmpleadoCreacion>

    @DELETE("usuarios/{id}")
    fun borrarEmpleado(
        @Path("id") id: String
    ): Call<Void>

    // Metodo para actualizar empleado
    @PUT("usuarios/{id}")
    fun actualizarEmpleado(
        @Path("id") id: String,
        @Body empleado: EmpleadoCreacion
    ): Call<EmpleadoCreacion>
}

