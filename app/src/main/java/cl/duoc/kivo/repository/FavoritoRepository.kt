package cl.duoc.kivo.repository

import kotlinx.coroutines.delay

/**
 * Repositorio simulado de Favoritos.
 * - Devuelve IDs de favoritos del usuario.
 * - Simula tiempo de respuesta de API con delay.
 */
class FavoritoRepository {

    // Lista interna de favoritos de prueba
    private val favoritosSimulados = listOf(1, 2, 3)

    /**
     * Obtiene los favoritos del usuario
     * @param userId ID del usuario (simulado)
     * @return lista de IDs de favoritos
     */
    suspend fun getFavoritos(userId: Int): List<Int> {
        delay(500) // simula tiempo de llamada a API
        return favoritosSimulados
    }
}
