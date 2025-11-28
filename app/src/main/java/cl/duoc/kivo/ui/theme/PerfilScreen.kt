package cl.duoc.kivo.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import cl.duoc.kivo.viewModel.PerfilViewModel
import cl.duoc.kivo.navigation.Routes

@Composable
fun PerfilScreen(
    navController: NavController,
    viewModel: PerfilViewModel
) {
    val session by viewModel.session.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Hola, ${session.nombre}")
        Spacer(modifier = Modifier.height(8.dp))
        Text("Email: ${session.email}")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.logout {
                // Navegar después de cerrar sesión
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.PERFIL) { inclusive = true }
                }
            }
        }) {
            Text("Cerrar sesión")
        }
    }
}
