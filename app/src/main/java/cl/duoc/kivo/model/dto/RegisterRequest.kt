package cl.duoc.kivo.model.dto

/**
 * Lo que envía el usuario al registrarse
 */
data class RegisterRequest(
    val nombre: String,
    val email: String,
    val password: String
)
