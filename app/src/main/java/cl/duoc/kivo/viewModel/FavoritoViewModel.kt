package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.repository.FavoritoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoritoViewModel(
    private val repo: FavoritoRepository = FavoritoRepository()
) : ViewModel() {

    private val _favoritos = MutableStateFlow<List<Int>>(emptyList())
    val favoritos: StateFlow<List<Int>> = _favoritos

    fun cargarFavoritos(userId: Int = 1) {
        viewModelScope.launch {
            _favoritos.value = repo.getFavoritos(userId)
        }
    }
}
