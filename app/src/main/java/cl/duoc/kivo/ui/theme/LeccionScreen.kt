package cl.duoc.kivo.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.kivo.ui.lecciones.LeccionViewModel

@Composable
fun LeccionScreen(viewModel: LeccionViewModel) {

    val lecciones by viewModel.lecciones.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    LaunchedEffect(Unit) { viewModel.cargarLecciones() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if (loading) Text("Cargando lecciones...")
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        LazyColumn {
            items(lecciones) { leccion ->
                Text(leccion.titulo, style = MaterialTheme.typography.titleMedium)
                Text(leccion.descripcion)
                Image(
                    painter = rememberAsyncImagePainter(leccion.imagenUrl),
                    contentDescription = leccion.titulo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .padding(vertical = 8.dp)
                )
                Divider()
            }
        }
    }
}
