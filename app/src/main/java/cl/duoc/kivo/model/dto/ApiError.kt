package cl.duoc.kivo.model.dto

/**
 * Solo para manejar errores si la API responde con JSON estructurado.
 */
data class ApiError(
    val error: String?,
    val message: String?
)
