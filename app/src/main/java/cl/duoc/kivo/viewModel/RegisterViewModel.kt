package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Maneja registro de usuario.
 * - Llama a AuthRepository para registrar
 * - Guarda sesión automáticamente
 */
class RegisterViewModel(
    private val authRepository: AuthRepository,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _isRegistered = MutableStateFlow(false)
    val isRegistered: StateFlow<Boolean> = _isRegistered

    fun register(nombre: String, email: String, password: String) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val result = authRepository.register(nombre, email, password)
                if (result != null) {
                    dataStoreManager.guardarSesion(
                        token = result.token,
                        userId = result.userId,
                        email = result.email,
                        nombre = result.nombre
                    )
                    _isRegistered.value = true
                } else {
                    _errorMessage.value = "No se pudo registrar"
                }
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}
