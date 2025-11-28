package cl.duoc.kivo.repository

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface FavoritesApi {
    @GET("users/{id}/favorites")
    suspend fun getFavoritos(@Path("id") userId: Int): List<Int>
}

class FavoritoRepository {

    private val api: FavoritesApi = Retrofit.Builder()
        .baseUrl("https://tuapi.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(FavoritesApi::class.java)

    suspend fun getFavoritos(userId: Int): List<Int> {
        return api.getFavoritos(userId)
    }
}
