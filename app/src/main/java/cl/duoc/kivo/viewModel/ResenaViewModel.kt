package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.repository.ReviewRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Envía reseñas y obtiene userId desde DataStore
 */
class ResenaViewModel(
    private val reviewRepository: ReviewRepository,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun enviarResena(calificacion: Float, texto: String) {
        viewModelScope.launch {
            _loading.value = true
            try {
                val session = dataStoreManager.sessionFlow
                session.collect { s ->
                    if (s.isLogged) {
                        reviewRepository.enviarResena(
                            userId = s.userId,
                            calificacion = calificacion,
                            texto = texto
                        )
                    }
                }
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}
