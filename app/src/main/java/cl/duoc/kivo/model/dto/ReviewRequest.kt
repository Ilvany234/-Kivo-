package cl.duoc.kivo.model.dto

/**
 * Reseña que se envía desde la app a la API.
 */
data class ReviewRequest(
    val userId: Int,
    val comentario: String
)
