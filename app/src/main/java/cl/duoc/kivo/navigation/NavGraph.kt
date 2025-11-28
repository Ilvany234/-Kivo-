package cl.duoc.kivo.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import cl.duoc.kivo.data.local.DataStoreManager
import cl.duoc.kivo.repository.LeccionRepository
import cl.duoc.kivo.ui.theme.*
import cl.duoc.kivo.viewModel.*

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
    NavHost(navController = navController, startDestination = startDestination) {

        composable(Routes.LOGIN) {
            val loginVM: LoginViewModel = viewModel()
            LoginScreen(navController, loginVM)
        }

        composable(Routes.REGISTER) {
            val registerVM: RegisterViewModel = viewModel()
            RegisterScreen(navController, registerVM)
        }

        composable(Routes.PERFIL) {
            val perfilVM: PerfilViewModel = viewModel()
            PerfilScreen(navController, perfilVM)
        }

        composable(Routes.RESENA) {
            val resenaVM: ResenaViewModel = viewModel()
            ResenasScreen(navController, resenaVM)
        }

        composable(Routes.FAVORITOS) {
            val favoritosVM: FavoritoViewModel = viewModel()
            FavoritosScreen(navController, favoritosVM)
        }

        composable(Routes.LECCIONES) {
            LeccionScreen(
                LeccionViewModel(
                    LeccionRepository(),
                    DataStoreManager(navController.context)
                )
            )
        }
    }
}
