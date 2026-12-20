package com.example.ui.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.PrimaryNeonViolet
import com.example.ui.theme.SecondaryCyan
import com.example.ui.theme.TertiaryPink

@Composable
fun AudioStudioScreen(
    voicePersona: String,
    ttsText: String,
    backgroundSfx: String,
    lipSyncEnabled: Boolean,
    onTtsTextChange: (String) -> Unit,
    onGenerateAudio: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Header Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(PrimaryNeonViolet.copy(alpha = 0.3f), TertiaryPink.copy(alpha = 0.2f))
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Audiotrack, contentDescription = null, tint = TertiaryPink, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Audio & Voiceover Studio", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Generate studio-grade neural voiceovers, background soundscapes, and precise lip-sync.", style = MaterialTheme.typography.bodySmall, color = Color.LightGray)
            }
        }

        // TTS Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Mic, contentDescription = null, tint = PrimaryNeonViolet)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Text-to-Speech Voiceover", fontWeight = FontWeight.Bold, color = Color.White)
                }

                Text(text = "Voice Persona: $voicePersona", color = SecondaryCyan, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)

                OutlinedTextField(
                    value = ttsText,
                    onValueChange = onTtsTextChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    placeholder = { Text("Enter script for voiceover...", color = Color.Gray) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryNeonViolet,
                        unfocusedBorderColor = DarkSurfaceVariant,
                        focusedContainerColor = DarkSurfaceVariant.copy(alpha = 0.4f),
                        unfocusedContainerColor = DarkSurfaceVariant.copy(alpha = 0.2f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

        // SFX & Lip Sync Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(text = "Soundscape & Synchronization", fontWeight = FontWeight.Bold, color = Color.White)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Background Soundscape", color = Color.White, fontWeight = FontWeight.Medium)
                        Text(text = backgroundSfx, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    }
                    OutlinedButton(onClick = { /* SFX changer */ }, shape = RoundedCornerShape(10.dp)) {
                        Text("Select SFX", fontSize = 12.sp)
                    }
                }

                Divider(color = DarkSurfaceVariant)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "AI Lip-Sync", color = Color.White, fontWeight = FontWeight.Medium)
                        Text(text = "Synchronize mouth movements with voiceover track", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    }
                    Switch(
                        checked = lipSyncEnabled,
                        onCheckedChange = { },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrimaryNeonViolet)
                    )
                }
            }
        }

        // Generate Audio Button
        Button(
            onClick = onGenerateAudio,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryNeonViolet),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(imageVector = Icons.Default.Audiotrack, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Synthesize Audio Track (10 Credits)", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
