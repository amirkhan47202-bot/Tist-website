package com.example.ui.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.JobStatus
import com.example.data.VideoJob
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.PrimaryNeonViolet
import com.example.ui.theme.SecondaryCyan
import com.example.ui.theme.TertiaryPink

@Composable
fun JobQueueScreen(
    jobs: List<VideoJob>,
    onCancelJob: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Async Job Queue", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                Text(text = "${jobs.size} Active/Recent", style = MaterialTheme.typography.bodyMedium, color = SecondaryCyan)
            }
        }

        if (jobs.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "No jobs in queue. Start generating videos!", color = Color.Gray)
                }
            }
        }

        items(jobs) { job ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = job.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                            Text(text = "Type: ${job.type} | Duration: ${job.durationSec}s", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        }

                        // Status Pill
                        val (statusText, statusColor) = when (job.status) {
                            JobStatus.QUEUED -> "Queued" to Color.Yellow
                            JobStatus.PROCESSING -> "Processing ${job.progress}%" to SecondaryCyan
                            JobStatus.COMPLETED -> "Completed" to Color.Green
                            JobStatus.FAILED -> "Failed / Cancelled" to TertiaryPink
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(statusColor.copy(alpha = 0.2f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(text = statusText, color = statusColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    if (job.status == JobStatus.PROCESSING) {
                        LinearProgressIndicator(
                            progress = { job.progress / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = SecondaryCyan,
                            trackColor = DarkSurfaceVariant
                        )
                    }

                    if (job.status == JobStatus.PROCESSING || job.status == JobStatus.QUEUED) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(onClick = { onCancelJob(job.id) }) {
                                Icon(imageVector = Icons.Default.Cancel, contentDescription = null, tint = TertiaryPink, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Cancel Job", color = TertiaryPink)
                            }
                        }
                    }
                }
            }
        }
    }
}
