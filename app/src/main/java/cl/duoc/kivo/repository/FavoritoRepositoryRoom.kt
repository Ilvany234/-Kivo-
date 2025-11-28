package cl.duoc.kivo.repository

import kotlinx.coroutines.delay

class FavoritoRepository {

    suspend fun getFavoritos(userId: Int): List<Int> {
        delay(500)
        return listOf(1, 2, 3)
    }
}
