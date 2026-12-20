package com.example.ui.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.VideoLibrary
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

@Composable
fun FaceSwapScreen(
    sourceVideoName: String,
    sourceFaceName: String,
    blendStrength: Float,
    featheredMask: Boolean,
    onBlendStrengthChange: (Float) -> Unit,
    onToggleFeatheredMask: () -> Unit,
    onGenerateFaceSwap: () -> Unit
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
                        colors = listOf(SecondaryCyan.copy(alpha = 0.3f), PrimaryNeonViolet.copy(alpha = 0.2f))
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Face, contentDescription = null, tint = SecondaryCyan, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Video & Face Swap Studio", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Seamlessly swap faces in video with ultra-realistic expression and lighting matching.", style = MaterialTheme.typography.bodySmall, color = Color.LightGray)
            }
        }

        // Source Video & Face selection card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(text = "Source Assets", fontWeight = FontWeight.Bold, color = Color.White)

                // Video selection
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.VideoLibrary, contentDescription = null, tint = PrimaryNeonViolet)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(text = "Base Video", color = Color.Gray, fontSize = 12.sp)
                            Text(text = sourceVideoName, color = Color.White, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    OutlinedButton(onClick = { /* sample picker */ }, shape = RoundedCornerShape(10.dp)) {
                        Text("Change", fontSize = 12.sp)
                    }
                }

                Divider(color = DarkSurfaceVariant)

                // Face selection
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Face, contentDescription = null, tint = SecondaryCyan)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(text = "Target Face Photo", color = Color.Gray, fontSize = 12.sp)
                            Text(text = sourceFaceName, color = Color.White, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    OutlinedButton(onClick = { /* sample picker */ }, shape = RoundedCornerShape(10.dp)) {
                        Text("Upload", fontSize = 12.sp)
                    }
                }
            }
        }

        // Blend Controls Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(text = "Blend & Mask Settings", fontWeight = FontWeight.Bold, color = Color.White)

                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Blend Strength", color = Color.LightGray, fontSize = 13.sp)
                        Text(text = "${(blendStrength * 100).toInt()}%", color = SecondaryCyan, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    Slider(
                        value = blendStrength,
                        onValueChange = onBlendStrengthChange,
                        colors = SliderDefaults.colors(thumbColor = SecondaryCyan, activeTrackColor = SecondaryCyan)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Feathered Edge Masking", color = Color.White, fontWeight = FontWeight.Medium)
                        Text(text = "Smooths boundary blending around hair and jawline", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    }
                    Switch(
                        checked = featheredMask,
                        onCheckedChange = { onToggleFeatheredMask() },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrimaryNeonViolet)
                    )
                }
            }
        }

        // Generate Button
        Button(
            onClick = onGenerateFaceSwap,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SecondaryCyan),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(imageVector = Icons.Default.Face, contentDescription = null, tint = Color.Black)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Start Face Swap (20 Credits)", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
