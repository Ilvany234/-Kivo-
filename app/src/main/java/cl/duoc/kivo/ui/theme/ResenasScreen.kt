package cl.duoc.kivo.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.kivo.viewModel.ResenaViewModel

@Composable
fun ResenasScreen(viewModel: ResenaViewModel  /* ViewModel */) {

    var calificacion by remember { mutableStateOf(0f) }
    var comentario by remember { mutableStateOf("") }

    val loading by viewModel.loading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(value = comentario, onValueChange = { comentario = it }, label = { Text("Comentario") })
        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { viewModel.enviarResena(calificacion, comentario) }, enabled = !loading) {
            Text(if (loading) "Enviando..." else "Enviar reseña")
        }

        errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
