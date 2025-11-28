package cl.duoc.kivo.model.dto

/**
 * Reseña que viene desde la API (ya almacenada)
 */
data class ReviewDto(
    val id: Int,
    val userName: String,
    val comentario: String,
    val fecha: String
)
