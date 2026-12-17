package id.landakgo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LandakGreen = Color(0xFF087D43)
private val PaleGreen = Color(0xFFEAF6EF)
private val Ink = Color(0xFF17231C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LandakGoApp() }
    }
}

data class ServiceItem(val title: String, val subtitle: String, val icon: ImageVector)

@Composable
fun LandakGoApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedService by remember { mutableStateOf<ServiceItem?>(null) }
    var pickup by remember { mutableStateOf("Lokasi penjemputan") }
    var destination by remember { mutableStateOf("") }

    val services = listOf(
        ServiceItem("Ojek motor", "Antar penumpang", Icons.Default.TwoWheeler),
        ServiceItem("Mobil", "Antar jemput", Icons.Default.DirectionsCar),
        ServiceItem("Kirim barang", "Paket dan dokumen", Icons.Default.Inventory2),
        ServiceItem("Pesan makanan", "Dari warung sekitar", Icons.Default.Restaurant)
    )

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = LandakGreen,
            onPrimary = Color.White,
            secondary = Color(0xFF43A66B),
            background = Color(0xFFF7FAF7),
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Color(0xFFF7FAF7),
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0; selectedService = null },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Beranda") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Default.ReceiptLong, null) },
                        label = { Text("Pesanan") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Default.Person, null) },
                        label = { Text("Akun") }
                    )
                }
            }
        ) { padding ->
            when {
                selectedService != null -> BookingScreen(
                    service = selectedService!!,
                    pickup = pickup,
                    onPickupChange = { pickup = it },
                    destination = destination,
                    onDestinationChange = { destination = it },
                    onBack = { selectedService = null }
                )
                selectedTab == 0 -> HomeScreen(
                    services = services,
                    onSelect = { selectedService = it },
                    modifier = Modifier.padding(padding)
                )
                selectedTab == 1 -> SimplePage("Pesanan", "Riwayat pesanan akan tampil di sini.", Modifier.padding(padding))
                else -> SimplePage("Akun saya", "Profil pelanggan LandakGo.", Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun HomeScreen(services: List<ServiceItem>, onSelect: (ServiceItem) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Halo, selamat datang 👋", color = Color.DarkGray, fontSize = 14.sp)
                Text("LandakGo", color = LandakGreen, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
                Text("Melayani seluruh Kabupaten Landak", color = Color.Gray, fontSize = 12.sp)
            }
            Box(
                Modifier.size(48.dp).background(PaleGreen, CircleShape),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Default.Person, null, tint = LandakGreen) }
        }
        Spacer(Modifier.height(22.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = LandakGreen),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("Perjalanan jadi lebih mudah", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text("Pesan layanan lokal dengan praktis bersama LandakGo.", color = Color.White.copy(alpha = .9f))
                Spacer(Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, null, tint = Color.White)
                    Text("Kabupaten Landak, Kalimantan Barat", color = Color.White, fontSize = 12.sp)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("Pilih layanan", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Text("Apa yang ingin kamu pesan hari ini?", color = Color.Gray, fontSize = 12.sp)
        Spacer(Modifier.height(12.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(services) { service ->
                Card(
                    modifier = Modifier.fillMaxWidth().height(142.dp).clickable { onSelect(service) },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.Center) {
                        Box(Modifier.size(48.dp).background(PaleGreen, CircleShape), contentAlignment = Alignment.Center) {
                            Icon(service.icon, null, tint = LandakGreen, modifier = Modifier.size(27.dp))
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(service.title, fontWeight = FontWeight.Bold, color = Ink)
                        Text(service.subtitle, color = Color.Gray, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun BookingScreen(
    service: ServiceItem,
    pickup: String,
    onPickupChange: (String) -> Unit,
    destination: String,
    onDestinationChange: (String) -> Unit,
    onBack: () -> Unit
) {
    var note by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TextButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null); Text(" Kembali") }
        Spacer(Modifier.height(10.dp))
        Text("Pesan ${service.title}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = LandakGreen)
        Text("Isi detail pesananmu", color = Color.Gray)
        Spacer(Modifier.height(22.dp))
        OutlinedTextField(value = pickup, onValueChange = onPickupChange, label = { Text("Lokasi penjemputan") }, leadingIcon = { Icon(Icons.Default.MyLocation, null) }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = destination, onValueChange = onDestinationChange, label = { Text("Lokasi tujuan / alamat penerima") }, leadingIcon = { Icon(Icons.Default.LocationOn, null) }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Catatan (opsional)") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = { submitted = true },
            enabled = destination.isNotBlank() && pickup.isNotBlank(),
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) { Text("Lanjutkan pesanan") }
        if (submitted) {
            Spacer(Modifier.height(12.dp))
            Card(colors = CardDefaults.cardColors(containerColor = PaleGreen)) {
                Text(
                    "Detail pesanan sudah diisi. Koneksi driver dan pengiriman pesanan akan diaktifkan pada tahap backend.",
                    modifier = Modifier.padding(14.dp),
                    color = LandakGreen
                )
            }
        }
    }
}

@Composable
fun SimplePage(title: String, message: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = LandakGreen)
        Spacer(Modifier.height(8.dp))
        Text(message, color = Color.Gray)
    }
}
