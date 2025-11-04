package sr.mobile.moviereviewapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import sr.mobile.moviereviewapp.ui.theme.MovieReviewAppTheme

@Composable
fun AvatarScreen(navController: NavController) {
    // Kita tidak perlu state lokal lagi!

    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Custom Avatar", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            // Box ini sekarang membaca langsung dari UserData
            Box(
                modifier = Modifier.size(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(painter = painterResource(id = R.drawable.wajah), contentDescription = "Base Face")
                // Membaca langsung dari UserData yang sudah reaktif
                if (UserData.avatarHairEnabled) { Image(painter = painterResource(id = R.drawable.rambut), contentDescription = "Hair") }
                if (UserData.avatarEyesEnabled) { Image(painter = painterResource(id = R.drawable.mata), contentDescription = "Eyes") }
                if (UserData.avatarMouthEnabled) { Image(painter = painterResource(id = R.drawable.mulut), contentDescription = "Mouth") }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Divider()

            // Checkbox sekarang langsung mengubah data global di UserData
            ComponentCheckbox(
                label = "Rambut",
                isChecked = UserData.avatarHairEnabled,
                onCheckedChange = { UserData.avatarHairEnabled = it }
            )
            ComponentCheckbox(
                label = "Mata",
                isChecked = UserData.avatarEyesEnabled,
                onCheckedChange = { UserData.avatarEyesEnabled = it }
            )
            ComponentCheckbox(
                label = "Mulut",
                isChecked = UserData.avatarMouthEnabled,
                onCheckedChange = { UserData.avatarMouthEnabled = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tombol sekarang hanya perlu menutup dialog, karena data sudah tersimpan real-time
            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Tutup")
            }
        }
    }
}

// Composable terpisah untuk baris Checkbox agar lebih rapi
@Composable
fun ComponentCheckbox(label: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = isChecked, onCheckedChange = onCheckedChange)
        Text(text = label, modifier = Modifier.padding(start = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun AvatarScreenPreview() {
    MovieReviewAppTheme {
        AvatarScreen(navController = rememberNavController())
    }
}