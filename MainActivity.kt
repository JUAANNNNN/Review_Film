package sr.mobile.moviereviewapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.dialog
import sr.mobile.moviereviewapp.ui.theme.MovieReviewAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MovieReviewAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 1. Buat NavController
                    val navController = rememberNavController()

                    // 2. Buat NavHost untuk mendefinisikan "peta" navigasi
                    NavHost(
                        navController = navController,
                        startDestination = "home" // <- Ubah ini menjadi "home"
                    ) {
                        // Daftarkan rute baru untuk home screen
                        composable(route = "home") {
                            HomeScreen(navController = navController)
                        }

                        // Rute-rute lain yang sudah ada
                        composable(route = "login") {
                            LoginScreen(navController = navController)
                        }
                        composable(route = "register") {
                            RegistrationScreen(navController = navController)
                        }
                        composable(route = "profile") {
                            ProfileScreen(navController = navController)
                        }
                        dialog(route = "avatar") {
                            AvatarScreen(navController = navController)
                        }
                        composable(route = "film_input") {
                            FilmInputScreen(navController = navController)
                        }
                        composable(route = "film_list") {
                            FilmListScreen(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
