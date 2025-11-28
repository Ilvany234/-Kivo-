package cl.duoc.kivo.repository

import cl.duoc.kivo.model.SessionModel
import kotlinx.coroutines.delay

class AuthRepository {

    suspend fun login(email: String, password: String): SessionModel? {
        delay(1000)
        return if (email == "test@kivo.com" && password == "1234") {
            SessionModel("mock_token_123", 1, email, "Juan Pérez", true)
        } else null
    }

    suspend fun register(nombre: String, email: String, password: String): SessionModel? {
        delay(1000)
        return SessionModel("mock_token_123", 2, email, nombre, true)
    }
}
