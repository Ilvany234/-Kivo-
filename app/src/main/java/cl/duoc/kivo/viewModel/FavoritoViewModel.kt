package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.repository.FavoritoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Maneja favoritos del usuario
 */
class FavoritoViewModel(
    private val favoritesRepository: FavoritoRepository,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _favoritos = MutableStateFlow<List<Int>>(emptyList())
    val favoritos: StateFlow<List<Int>> = _favoritos

    fun cargarFavoritos() {
        viewModelScope.launch {
            val session = dataStoreManager.sessionFlow
            session.collect { s ->
                if (s.isLogged) {
                    val favs = favoritesRepository.getFavoritos(s.userId)
                    _favoritos.value = favs
                }
            }
        }
    }
}
