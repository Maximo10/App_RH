package com.example.movil

object RetrofitClient {
    private const val base_url = "https://api-movil-five.vercel.app/api/"
    val instance: ApiServices by lazy {
        val retrofit = retrofit2.Retrofit.Builder()
            .baseUrl(base_url)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()

        retrofit.create(ApiServices::class.java)
    }
}

