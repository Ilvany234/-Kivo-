package cl.duoc.kivo.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cl.duoc.kivo.viewModel.ResenaViewModel

@Composable
fun ResenasScreen(
    navController: NavHostController,
    viewModel: ResenaViewModel
) {
    var comentario by remember { mutableStateOf("") }
    var calificacion by remember { mutableStateOf(5f) }

    val resenas by viewModel.resenas.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        OutlinedTextField(
            value = comentario,
            onValueChange = { comentario = it },
            label = { Text("Comentario") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.enviarResena(calificacion, comentario) },
            enabled = !loading
        ) {
            Text(if (loading) "Enviando..." else "Enviar reseña")
        }

        errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Reseñas existentes:", style = MaterialTheme.typography.titleMedium)

        LazyColumn(modifier = Modifier.fillMaxSize().padding(top = 8.dp)) {
            items(resenas) { resena ->
                Text("${resena.usuario}: ${resena.comentario}")
                Divider(modifier = Modifier.padding(vertical = 4.dp))
            }
        }
    }
}
