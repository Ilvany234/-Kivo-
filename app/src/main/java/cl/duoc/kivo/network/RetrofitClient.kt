package cl.duoc.kivo.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Cliente Retrofit que usará GSON como conversor JSON
 */
object RetrofitClient {

    private const val BASE_URL = "https://tu-api-falsa-o-real.com/api/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())  // ← GSON
            .build()
            .create(ApiService::class.java)
    }
}
