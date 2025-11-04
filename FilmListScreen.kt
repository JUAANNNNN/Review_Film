package sr.mobile.moviereviewapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun FilmListScreen(navController: NavController) {
    // Ambil daftar film langsung dari "database" sementara kita.
    // Karena FilmData.filmList adalah mutableStateListOf,
    // Composable ini akan otomatis update (recompose) saat ada film baru.
    val filmList = FilmData.filmList

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Daftar Film",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (filmList.isEmpty()) {
                // Tampilkan pesan jika daftar kosong
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Belum ada film yang di-upload.\nSilakan tambahkan film baru dari Halaman Utama.",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                // Tampilkan daftar film menggunakan LazyColumn
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp) // Jarak antar item
                ) {
                    // Gunakan ID unik sebagai 'key' untuk performa
                    items(filmList, key = { it.id }) { film ->
                        FilmListItem(film = film)
                    }
                }
            }
        }
    }
}