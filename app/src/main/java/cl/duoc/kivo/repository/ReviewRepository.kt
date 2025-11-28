package cl.duoc.kivo.repository

import kotlinx.coroutines.delay

class ReviewRepository {

    suspend fun enviarResena(userId: Int, calificacion: Float, texto: String) {
        delay(500)
        println("Reseña enviada: userId=$userId, calificacion=$calificacion, texto=$texto")
    }
}
