package cl.duoc.kivo.model.dto

data class RegisterResponse(
    val success: Boolean,
    val userId: Int?,
    val message: String?
)
