package cl.duoc.kivo.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.model.SessionModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

/**
 * ViewModel para mostrar información del usuario
 */
class PerfilViewModel(
    val dataStoreManager: DataStoreManager
) : ViewModel() {

    val session: StateFlow<SessionModel> = dataStoreManager.sessionFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, SessionModel())
}
