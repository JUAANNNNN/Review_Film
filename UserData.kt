package sr.mobile.moviereviewapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object UserData {
    var currentUser: User? = null

    // Ubah dari Boolean biasa menjadi State yang bisa dipantau
    var avatarHairEnabled by mutableStateOf(true)
    var avatarEyesEnabled by mutableStateOf(true)
    var avatarMouthEnabled by mutableStateOf(true)
}