package cl.duoc.kivo.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import cl.duoc.kivo.navigation.Routes
import cl.duoc.kivo.viewModel.LoginViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: LoginViewModel  /* inyecta tu ViewModel */) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val isLogged by viewModel.isLogged.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    // Navegación automática si ya está logueado
    LaunchedEffect(isLogged) {
        if (isLogged) {
            navController.navigate(Routes.PERFIL) {
                popUpTo(Routes.LOGIN) { inclusive = true }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.login(email, password) },
            enabled = !loading
        ) {
            Text(if (loading) "Cargando..." else "Login")
        }

        errorMessage?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(onClick = { navController.navigate(Routes.REGISTER) }) {
            Text("¿No tienes cuenta? Regístrate")
        }
    }
}
