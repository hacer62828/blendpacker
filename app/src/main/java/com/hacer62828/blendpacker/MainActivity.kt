package com.hacer62828.blendpacker

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090B0E)
private val Panel = Color(0xFF15191F)
private val Accent = Color(0xFF78D7A2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BlendPackerScreen() }
    }
}

@Composable
private fun BlendPackerScreen() {
    var selected by remember { mutableStateOf<Uri?>(null) }
    var fileName by remember { mutableStateOf("No project selected") }
    var status by remember { mutableStateOf("Choose a ZIP, GLB or GLTF project to get started.") }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            selected = uri
            fileName = uri.lastPathSegment?.substringAfterLast('/') ?: "Selected project"
            status = "Selected. The conversion engine still needs to be integrated."
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Accent,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            Modifier.fillMaxSize().background(Bg).padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Spacer(Modifier.height(18.dp))
            Text("BLENDPACKER", fontSize = 25.sp, fontWeight = FontWeight.Black, color = Color.White)
            Text("3D PROJECT CONVERTER", fontSize = 11.sp, color = Accent, letterSpacing = 2.sp)
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("▧", fontSize = 48.sp, color = Accent)
                    Text("Select your 3D project", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("ZIP · GLB · GLTF", color = Color.LightGray, fontSize = 13.sp)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { picker.launch(arrayOf("application/zip", "model/gltf-binary", "model/gltf+json", "application/octet-stream")) },
                        modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF29332F))) {
                        Text("CHOOSE FILE")
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(fileName, color = Color.LightGray, fontSize = 12.sp)
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("OUTPUT", fontWeight = FontWeight.Bold, color = Color.White)
                    SettingRow("Single .blend file", "ON")
                    SettingRow("Pack textures", "ON")
                    SettingRow("Keep source files safe", "ON")
                }
            }
            Button(
                onClick = { status = "The UI is in place, but a Blender-compatible engine is not bundled yet. No output has been generated." },
                enabled = selected != null,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color(0xFF07120B))
            ) { Text("CONVERT TO BLEND", fontWeight = FontWeight.Black) }
            Text(status, color = Color(0xFFB7C0C9), fontSize = 13.sp)
            Spacer(Modifier.weight(1f))
            Text("BlendPacker 0.1.0 · Android", color = Color(0xFF69737D), fontSize = 11.sp)
        }
    }
}

@Composable
private fun SettingRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Color(0xFFD8DEE5), fontSize = 14.sp)
        Text(value, color = Accent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
    }
}
