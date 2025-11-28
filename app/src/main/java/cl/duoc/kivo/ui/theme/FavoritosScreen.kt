package cl.duoc.kivo.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cl.duoc.kivo.viewModel.FavoritoViewModel

@Composable
fun FavoritosScreen(
    navController: NavHostController,
    viewModel: FavoritoViewModel
) {
    val favoritos by viewModel.favoritos.collectAsState()

    LaunchedEffect(Unit) { viewModel.cargarFavoritos() }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        items(favoritos) { item ->
            Text("Favorito ID: $item")
            Divider(modifier = Modifier.padding(vertical = 4.dp))
        }
    }
}
