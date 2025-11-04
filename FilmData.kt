package sr.mobile.moviereviewapp

import androidx.compose.runtime.mutableStateListOf

/**
 * Penyimpanan "database" sementara untuk menampung semua film
 * yang telah di-submit oleh pengguna.
 */
object FilmData {
    // Gunakan mutableStateListOf agar Compose bisa "melihat"
    // saat ada film baru yang ditambahkan ke daftar ini.
    val filmList = mutableStateListOf<Film>()
}