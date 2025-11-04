package sr.mobile.moviereviewapp

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult // <-- Import
import androidx.activity.result.contract.ActivityResultContracts // <-- Import
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale // <-- Import
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource // <-- Import
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign // <-- Import
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage // <-- Import dari Coil
import sr.mobile.moviereviewapp.ui.theme.MovieReviewAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmInputScreen(
    navController: NavController,
    filmInputViewModel: FilmInputViewModel = viewModel()
) {
    // Ambil state dari ViewModel (hal. 44)
    val uiState by filmInputViewModel.uiState.collectAsState()
    val context = LocalContext.current

    // Tampilkan hasil submit (data gabungan) saat state berubah
    LaunchedEffect(uiState.submitResult) {
        uiState.submitResult?.let { result ->
            Toast.makeText(context, "Data Terkirim: $result", Toast.LENGTH_LONG).show()
            filmInputViewModel.resetSubmitResult() // Reset agar tidak tampil lagi
            navController.popBackStack() // Kembali ke layar sebelumnya
        }
    }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri: Uri? ->
            // Panggil event di ViewModel saat gambar dipilih
            filmInputViewModel.onPosterUriChanged(uri)
        }
    )

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Input Film Baru",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(24.dp))

            // --- AREA PREVIEW POSTER ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline,
                        RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (uiState.posterUri != null) {
                    // Tampilkan gambar jika URI sudah ada (menggunakan Coil)
                    AsyncImage(
                        model = uiState.posterUri,
                        contentDescription = "Poster Film",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    // Tampilkan placeholder jika belum ada gambar
                    Text(
                        text = "Poster Preview",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // --- TOMBOL PILIH POSTER ---
            OutlinedButton(
                onClick = {
                    // Buka galeri/file picker
                    imagePickerLauncher.launch("image/*")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Pilih Poster Film")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Input Judul
            OutlinedTextField(
                value = uiState.judul,
                onValueChange = { filmInputViewModel.onJudulChanged(it) },
                label = { Text("Judul Film") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = uiState.isJudulError, // Validasi dari ViewModel
                supportingText = {
                    if (uiState.isJudulError) Text("Judul tidak boleh kosong")
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Input Genre
            OutlinedTextField(
                value = uiState.genre,
                onValueChange = { filmInputViewModel.onGenreChanged(it) },
                label = { Text("Genre (cth: Aksi, Komedi, Horor)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = uiState.isGenreError, // Validasi dari ViewModel
                supportingText = {
                    if (uiState.isGenreError) Text("Genre tidak boleh kosong")
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Input Durasi
            OutlinedTextField(
                value = uiState.durasi,
                onValueChange = { filmInputViewModel.onDurasiChanged(it) },
                label = { Text("Durasi (dalam menit)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = uiState.isDurasiError, // Validasi dari ViewModel
                supportingText = {
                    if (uiState.isDurasiError) Text("Durasi tidak boleh kosong")
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Input Sinopsis
            OutlinedTextField(
                value = uiState.sinopsis,
                onValueChange = { filmInputViewModel.onSinopsisChanged(it) },
                label = { Text("Sinopsis") },
                modifier = Modifier.fillMaxWidth().height(150.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tombol Submit
            Button(
                onClick = { filmInputViewModel.submitData() }, // Panggil event di ViewModel
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Submit Film")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FilmInputScreenPreview() {
    MovieReviewAppTheme {
        FilmInputScreen(navController = rememberNavController())
    }
}