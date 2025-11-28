package cl.duoc.kivo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.navigation.NavGraph
import cl.duoc.kivo.navigation.Routes
import kotlinx.coroutines.flow.first

class MainActivity : ComponentActivity() {

    private lateinit var dataStoreManager: DataStoreManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataStoreManager = DataStoreManager(this)

        setContent {
            val navController = rememberNavController()
            var startDestination by remember { mutableStateOf<String?>(null) }

            LaunchedEffect(Unit) {
                val session = dataStoreManager.sessionFlow.first()
                startDestination = if (session.isLogged) Routes.PERFIL else Routes.LOGIN
            }

            startDestination?.let {
                Surface(color = MaterialTheme.colorScheme.background) {
                    NavGraph(navController = navController, startDestination = it)
                }
            }
        }
    }
}
