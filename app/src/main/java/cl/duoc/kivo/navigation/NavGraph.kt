package cl.duoc.kivo.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.repository.LeccionRepository
import cl.duoc.kivo.ui.lecciones.LeccionViewModel
import cl.duoc.kivo.ui.theme.*

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val PERFIL = "perfil"
    const val RESENA = "resena"
    const val FAVORITOS = "favoritos"
    const val LECCIONES = "lecciones"
}

@Composable
fun NavGraph(navController: NavHostController, startDestination: String) {
    NavHost(navController, startDestination) {
        composable(Routes.LOGIN) { LoginScreen(navController) }
        composable(Routes.REGISTER) { RegisterScreen(navController) }
        composable(Routes.PERFIL) { PerfilScreen(navController) }
        composable(Routes.RESENA) { ResenasScreen() }
        composable(Routes.FAVORITOS) { FavoritosScreen() }
        composable(Routes.LECCIONES) { LeccionScreen(
            LeccionViewModel(
                LeccionRepository(),
                DataStoreManager(navController.context)
            )
        ) }
    }
}
