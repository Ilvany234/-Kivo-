package cl.duoc.kivo.model.dto

/**
 * Respuesta que envía la API cuando el login es exitoso.
 * Usamos token porque normalmente las APIs dan uno.
 */
data class LoginResponse(
    val success: Boolean,
    val token: String?,       // se guarda en DataStore
    val userId: Int?,         // se guarda para favoritos personales
    val message: String?      // mensaje del backend
)
