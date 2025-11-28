package cl.duoc.kivo.repository

import cl.duoc.kivo.model.SessionModel
import kotlinx.coroutines.delay

class AuthRepository {

    // Simula login exitoso con email test
    suspend fun login(email: String, password: String): SessionModel? {
        delay(1000) // simula tiempo de API
        return if (email == "test@kivo.com" && password == "1234") {
            SessionModel(
                token = "mock_token_123",
                userId = 1,
                email = email,
                nombre = "Juan Pérez",
                isLogged = true
            )
        } else null
    }

    // Simula registro exitoso
    suspend fun register(nombre: String, email: String, password: String): SessionModel? {
        delay(1000)
        return SessionModel(
            token = "mock_token_123",
            userId = 2,
            email = email,
            nombre = nombre,
            isLogged = true
        )
    }
}
