package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.model.SessionModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PerfilViewModel(
    val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _session = MutableStateFlow(SessionModel())
    val session: StateFlow<SessionModel> = _session

    init {
        // Observar sesión en tiempo real
        viewModelScope.launch {
            dataStoreManager.sessionFlow.collect { s ->
                _session.value = s
            }
        }
    }

    // Función logout que ejecuta la suspend function cerrarSesion()
    fun logout(onComplete: () -> Unit) {
        viewModelScope.launch {
            dataStoreManager.cerrarSesion()
            onComplete()
        }
    }
}
