package cl.duoc.kivo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.navigation.NavGraph
import cl.duoc.kivo.navigation.Routes
import cl.duoc.kivo.ui.theme.KivoTheme
import kotlinx.coroutines.flow.first

// 1. Define un estado sellado para representar los estados de la UI
sealed class UiState {
    object Loading : UiState()
    data class Loaded(val startDestination: String) : UiState()
}

class MainActivity : ComponentActivity() {

    private lateinit var dataStoreManager: DataStoreManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataStoreManager = DataStoreManager(this)

        setContent {
            KivoTheme {
                // 2. Usa una variable de estado para controlar la UI
                var uiState by remember { mutableStateOf<UiState>(UiState.Loading) }

                // 3. Usa LaunchedEffect para realizar la operación asíncrona de forma segura
                LaunchedEffect(Unit) {
                    val session = dataStoreManager.sessionFlow.first()
                    val destination = if (session.isLogged) Routes.PERFIL else Routes.LOGIN
                    uiState = UiState.Loaded(startDestination = destination)
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 4. Reacciona al estado actual de la UI
                    when (val state = uiState) {
                        is UiState.Loading -> {
                            // Muestra un indicador de carga mientras se decide la ruta
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                        is UiState.Loaded -> {
                            // Una vez cargado, muestra el NavGraph con la ruta correcta
                            val navController = rememberNavController()
                            NavGraph(
                                navController = navController,
                                startDestination = state.startDestination
                            )
                        }
                    }
                }
            }
        }
    }
}
