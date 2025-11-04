package sr.mobile.moviereviewapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import android.net.Uri
import java.util.UUID

/**
 * ViewModel untuk mengelola state dan logika validasi dari FilmInputScreen.
 * Sesuai dengan materi [AppViewModel] (hal. 30).
 */
class FilmInputViewModel : ViewModel() {

    // Gunakan backing property untuk StateFlow (hal. 34-35)
    private val _uiState = MutableStateFlow(FilmInputUiState())
    val uiState: StateFlow<FilmInputUiState> = _uiState.asStateFlow()

    // --- Event Handler untuk setiap input ---

    fun onJudulChanged(judul: String) {
        _uiState.update { currentState ->
            currentState.copy(
                judul = judul,
                isJudulError = judul.isBlank() // Validasi langsung
            )
        }
    }

    fun onGenreChanged(genre: String) {
        _uiState.update { currentState ->
            currentState.copy(
                genre = genre,
                isGenreError = genre.isBlank() // Validasi langsung
            )
        }
    }

    fun onDurasiChanged(durasi: String) {
        // Hanya izinkan angka
        if (durasi.all { it.isDigit() }) {
            _uiState.update { currentState ->
                currentState.copy(
                    durasi = durasi,
                    isDurasiError = durasi.isBlank() // Validasi langsung
                )
            }
        }
    }

    fun onSinopsisChanged(sinopsis: String) {
        _uiState.update { currentState ->
            currentState.copy(sinopsis = sinopsis)
            // Sinopsis boleh kosong, tidak perlu validasi error
        }
    }

    fun onPosterUriChanged(uri: Uri?) {
        _uiState.update { currentState ->
            currentState.copy(posterUri = uri)
        }
    }

    // Panggil ini dari UI setelah Toast/Snackbar ditampilkan
    fun resetSubmitResult() {
        _uiState.update { it.copy(submitResult = null) }
    }

    // --- Logika Submit (Sesuai Tugas: Validasi & Proses Data) ---

    fun submitData() {
        val currentState = _uiState.value

        // 1. Validasi Akhir
        val hasError = currentState.judul.isBlank() ||
                currentState.genre.isBlank() ||
                currentState.durasi.isBlank()

        if (hasError) {
            // Tampilkan semua error jika ada field yang kosong
            _uiState.update {
                it.copy(
                    isJudulError = it.judul.isBlank(),
                    isGenreError = it.genre.isBlank(),
                    isDurasiError = it.durasi.isBlank()
                )
            }
            return // Hentikan submit
        }

        // 2. Proses/Gabungkan Data (Syarat Tugas)
        val posterStatus = if (currentState.posterUri != null) "dengan poster" else "tanpa poster"
        val newFilm = Film(
            id = UUID.randomUUID().toString(), // Buat ID unik
            judul = currentState.judul,
            genre = currentState.genre,
            durasi = currentState.durasi,
            sinopsis = currentState.sinopsis,
            posterUri = currentState.posterUri
        )
        FilmData.filmList.add(newFilm)

        val combinedData = "Film: ${currentState.judul} berhasil ditambahkan!"
        _uiState.update {
            it.copy(
                submitResult = combinedData
            )
        }

        // 4. Reset form setelah berhasil
        resetForm()
    }

    private fun resetForm() {
        // Reset form tapi JANGAN reset 'submitResult' agar bisa dibaca UI
        _uiState.update {
            FilmInputUiState(submitResult = it.submitResult)
        }
    }
}