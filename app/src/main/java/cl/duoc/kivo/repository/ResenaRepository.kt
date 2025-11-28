package cl.duoc.kivo.repository

import cl.duoc.kivo.model.ResenaModel
import kotlinx.coroutines.delay

class ResenaRepository {

    private val listaResenas = mutableListOf(
        ResenaModel("Ana", "Excelente explicación, muy clara y fácil de seguir. Me encantó cómo cada tema se presenta paso a paso."),
        ResenaModel("Carlos", "Me ayudó mucho a entender los conceptos básicos. Definitivamente me está dando una gran primera experiencia."),
        ResenaModel("María", "Buen ritmo y contenido interesante. Las lecciones son dinámicas y explican justo lo necesario.")
    )

    // Obtener todas las reseñas
    fun getResenas(): List<ResenaModel> = listaResenas

    // Enviar nueva reseña (simulado con delay)
    suspend fun enviarResena(userId: Int, calificacion: Float, texto: String) {
        delay(500) // simula tiempo de API
        listaResenas.add(ResenaModel("Usuario $userId", texto))
    }
}
