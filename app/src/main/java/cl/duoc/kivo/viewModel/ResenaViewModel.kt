package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.model.ResenaModel
import cl.duoc.kivo.repository.ResenaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ResenaViewModel(
    private val repo: ResenaRepository = ResenaRepository()
) : ViewModel() {

    private val _resenas = MutableStateFlow<List<ResenaModel>>(emptyList())
    val resenas: StateFlow<List<ResenaModel>> = _resenas

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    init {
        cargarResenas()
    }

    // Cargar reseñas existentes
    fun cargarResenas() {
        _resenas.value = repo.getResenas()
    }

    // Enviar nueva reseña
    fun enviarResena(calificacion: Float, texto: String, userId: Int = 1) {
        viewModelScope.launch {
            try {
                _loading.value = true
                repo.enviarResena(userId, calificacion, texto)
                _resenas.value = repo.getResenas() // actualizar lista
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}
