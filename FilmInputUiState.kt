package sr.mobile.moviereviewapp

/**
 * Data class untuk menampung state dari UI input film.
 * Ini sesuai dengan [AppUiState] di materi (hal. 31).
 */
import android.net.Uri
data class FilmInputUiState(
    // Data untuk form
    val judul: String = "",
    val genre: String = "",
    val durasi: String = "", // Kita simpan sebagai String, validasi di ViewModel
    val sinopsis: String = "",
    val posterUri: Uri? = null,

    // State untuk validasi (sesuai tugas)
    val isJudulError: Boolean = false,
    val isGenreError: Boolean = false,
    val isDurasiError: Boolean = false,

    // State untuk hasil submit (sesuai tugas "data diolah/digabungkan")
    val submitResult: String? = null
)