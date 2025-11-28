package cl.duoc.kivo.model

/**
 * Representa los datos que quedan guardados cuando un usuario inicia sesión.
 * Esto permite que la app recuerde el login incluso al reiniciar.
 */
data class SessionModel(
    val token: String = "",
    val userId: Int = -1,
    val email: String = "",
    val nombre: String = "",
    val isLogged: Boolean = false
)
