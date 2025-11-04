package sr.mobile.moviereviewapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import sr.mobile.moviereviewapp.ui.theme.MovieReviewAppTheme

@Composable
fun ProfileScreen(navController: NavController) {
    // Ambil data user dari "penyimpanan sementara"
    val user = UserData.currentUser

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surfaceVariant // Warna latar belakang sedikit abu-abu
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Header
            Text(text = "My Profile", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(24.dp))

            // Avatar
            // Area untuk menampilkan tumpukan gambar avatar kustom
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape) // Avatar tetap lingkaran
                    .background(Color.LightGray)
                    .wrapContentSize(Alignment.Center) // Pusatkan jika gambarnya lebih kecil
            ) {
                // Gambar dasar selalu tampil
                Image(
                    painter = painterResource(id = R.drawable.wajah),
                    contentDescription = "Base Face",
                    modifier = Modifier.fillMaxSize(), // Sesuaikan ukuran dengan Box
                    contentScale = ContentScale.Crop
                )

                // Komponen lain tampil berdasarkan state dari UserData
                if (UserData.avatarHairEnabled) {
                    Image(
                        painter = painterResource(id = R.drawable.rambut),
                        contentDescription = "Hair",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                if (UserData.avatarEyesEnabled) {
                    Image(
                        painter = painterResource(id = R.drawable.mata),
                        contentDescription = "Eyes",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                if (UserData.avatarMouthEnabled) {
                    Image(
                        painter = painterResource(id = R.drawable.mulut),
                        contentDescription = "Mouth",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Menampilkan nama lengkap dan username jika data user ada
            if (user != null) {
                Text(
                    text = "${user.firstName} ${user.lastName}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "@${user.username}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Card yang berisi detail informasi
            Card(
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    if (user != null) {
                        ProfileInfoRow(icon = Icons.Default.Email, label = "Email", value = user.email)
                        ProfileInfoRow(icon = Icons.Default.Phone, label = "Telepon", value = user.phoneNumber)
                        ProfileInfoRow(icon = Icons.Default.DateRange, label = "Tanggal Lahir", value = user.birthDate)
                        ProfileInfoRow(icon = Icons.Default.Person, label = "Jenis Kelamin", value = user.gender)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f)) // Mendorong tombol ke

            Button(onClick = { navController.navigate("avatar") }) {
                Text("Ubah Avatar")
            }

            Spacer(modifier = Modifier.weight(1f))

            // Tombol Logout
            Button(
                onClick = {
                    // 1. Hapus data user saat logout
                    UserData.currentUser = null
                    // 2. Kembali ke halaman login
                    navController.navigate("login") {
                        popUpTo(0) // Hapus semua riwayat navigasi
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Icon(imageVector = Icons.Default.Logout, contentDescription = "Logout Icon")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Logout")
            }
        }
    }
}

// Composable terpisah untuk baris info agar lebih rapi
@Composable
fun ProfileInfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Text(text = value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
        }
    }
    Divider()
}


@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    // Simulasi data untuk preview
    UserData.currentUser = User("Zahwan", "Ardy", "zahwanardy", "z.ardy@email.com", "08123456789", "01/01/2000", "Pria")
    MovieReviewAppTheme {
        ProfileScreen(navController = rememberNavController())
    }
}