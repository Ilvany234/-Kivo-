package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.model.SessionModel
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.repository.LeccionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class Leccion(
    val id: Int,
    val titulo: String,
    val nivel: String,
    val descripcion: String,
    val imagenRes: Int // Drawable resource
)

class LeccionViewModel(
    private val leccionRepository: LeccionRepository,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _lecciones = MutableStateFlow<List<Leccion>>(emptyList())
    val lecciones: StateFlow<List<Leccion>> = _lecciones

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _usuario: MutableStateFlow<SessionModel?> = MutableStateFlow(null)
    val usuario: StateFlow<SessionModel?> = _usuario

    init {
        // Cargar usuario logueado
        viewModelScope.launch {
            dataStoreManager.sessionFlow.collect { session ->
                if (session.isLogged) {
                    _usuario.value = session
                }
            }
        }
    }

    fun cargarLecciones() {
        viewModelScope.launch {
            _loading.value = true
            _errorMessage.value = null
            try {
                val listaRepo = leccionRepository.getLecciones()
                // Mapear LeccionModel a Leccion
                _lecciones.value = listaRepo.mapIndexed { index, lm ->
                    Leccion(
                        id = index,
                        titulo = lm.titulo,
                        nivel = lm.nivel,
                        descripcion = lm.descripcion,
                        imagenRes = lm.imagenResId
                    )
                }
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}
