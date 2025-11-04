package sr.mobile.moviereviewapp

import android.net.Uri

/**
 * Mewakili satu objek film yang sudah jadi.
 * Berbeda dari FilmInputUiState, yang hanya untuk state form.
 */
data class Film(
    val id: String,
    val judul: String,
    val genre: String,
    val durasi: String,
    val sinopsis: String,
    val posterUri: Uri?
)