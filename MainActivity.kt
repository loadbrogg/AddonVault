package com.addonvault.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF0B0D12)
private val Card = Color(0xFF151821)
private val Accent = Color(0xFF7C5CFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { AddonVaultApp() } }
}

@Composable fun AddonVaultApp() {
    var selected by remember { mutableStateOf(0) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Accent, background = Bg, surface = Card)) {
        Scaffold(containerColor = Bg, bottomBar = { NavigationBar(containerColor = Card) {
            listOf(Icons.Default.Home to "Home", Icons.Default.CloudUpload to "Backup", Icons.Default.Settings to "Settings").forEachIndexed { i, item ->
                NavigationBarItem(selected = selected == i, onClick = { selected = i }, icon = { Icon(item.first, null) }, label = { Text(item.second) })
            }
        } }) { p -> Box(Modifier.padding(p).fillMaxSize()) { when(selected) { 0 -> Home(); 1 -> Backup(); else -> Settings() } } }
    }
}

@Composable fun Home() {
    Column(Modifier.padding(20.dp).fillMaxSize()) {
        Text("AddonVault", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text("Semua add-on lu, aman di satu tempat.", color = Color.LightGray)
        Spacer(Modifier.height(24.dp))
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Card), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.AccountCircle, null, tint = Accent, modifier = Modifier.size(48.dp)); Spacer(Modifier.width(12.dp)); Column { Text("Belum login", fontWeight = FontWeight.Bold); Text("Login Google untuk sinkronisasi", color = Color.Gray) } }
                Spacer(Modifier.height(16.dp)); Button(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) { Icon(Icons.Default.Login, null); Spacer(Modifier.width(8.dp)); Text("Login dengan Google") }
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("Backup terakhir", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.height(10.dp))
        EmptyState()
    }
}

@Composable fun Backup() {
    Column(Modifier.padding(20.dp).fillMaxSize()) {
        Text("Backup", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text("Upload ZIP add-on lu ke penyimpanan cloud.", color = Color.Gray)
        Spacer(Modifier.height(24.dp))
        Button(onClick = {}, modifier = Modifier.fillMaxWidth().height(58.dp), shape = RoundedCornerShape(16.dp)) { Icon(Icons.Default.FolderOpen, null); Spacer(Modifier.width(8.dp)); Text("Pilih File ZIP") }
        Spacer(Modifier.height(16.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Card), shape = RoundedCornerShape(18.dp)) { Column(Modifier.padding(18.dp)) { Text("Storage", fontWeight = FontWeight.Bold); Spacer(Modifier.height(10.dp)); LinearProgressIndicator(progress = { 0f }, modifier = Modifier.fillMaxWidth()); Spacer(Modifier.height(8.dp)); Text("0 B digunakan", color = Color.Gray) } }
    }
}

@Composable fun Settings() { Column(Modifier.padding(20.dp)) { Text("Settings", fontSize = 30.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.height(20.dp)); Text("AddonVault v1.0", color = Color.Gray); Spacer(Modifier.height(12.dp)); Text("Cloud sync dan login Google akan dihubungkan di tahap berikutnya.") } }

@Composable fun EmptyState() { Card(colors = CardDefaults.cardColors(containerColor = Card), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) { Column(Modifier.padding(30.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) { Icon(Icons.Default.Inventory2, null, tint = Color.Gray, modifier = Modifier.size(54.dp)); Spacer(Modifier.height(10.dp)); Text("Belum ada backup", fontWeight = FontWeight.Bold); Text("Upload add-on pertama lu dari tab Backup.", color = Color.Gray) } } }
