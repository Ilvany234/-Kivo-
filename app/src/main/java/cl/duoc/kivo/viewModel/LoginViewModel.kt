package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Maneja la lógica de login.
 * - Llama a AuthRepository para autenticar
 * - Guarda sesión en DataStore si login exitoso
 * - Controla estado de loading y errores
 */
class LoginViewModel(
    private val authRepository: AuthRepository,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _isLogged = MutableStateFlow(false)
    val isLogged: StateFlow<Boolean> = _isLogged

    fun login(email: String, password: String) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val result = authRepository.login(email, password)
                if (result != null) {
                    // Guardar sesión en DataStore
                    dataStoreManager.guardarSesion(
                        token = result.token,
                        userId = result.userId,
                        email = result.email,
                        nombre = result.nombre
                    )
                    _isLogged.value = true
                } else {
                    _errorMessage.value = "Usuario o contraseña incorrectos"
                }
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}

