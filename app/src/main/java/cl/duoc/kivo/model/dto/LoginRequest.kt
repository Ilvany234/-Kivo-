package cl.duoc.kivo.model.dto

/**
 * Enviado por el usuario cuando quiere iniciar sesión
 */
data class LoginRequest(
    val email: String,
    val password: String
)
