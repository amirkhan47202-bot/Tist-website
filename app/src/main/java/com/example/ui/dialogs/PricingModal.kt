package com.example.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.WorkspacePremium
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
fun PricingModal(
    onDismiss: () -> Unit,
    onPurchase: (Int, String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.8f))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 480.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.WorkspacePremium,
                            contentDescription = null,
                            tint = PrimaryNeonViolet,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "AuraVideo Credits",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.size(48.dp)) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.LightGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Unlock more generation power with high-speed GPU rendering and 4K unwatermarked exports.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Tier 1
                CreditTierCard(
                    title = "Starter Pack",
                    credits = "100 Credits",
                    price = "$9.99",
                    isPopular = false,
                    onSelect = {
                        onPurchase(100, "Starter Pack")
                        onDismiss()
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Tier 2 (Popular)
                CreditTierCard(
                    title = "Pro Studio",
                    credits = "500 Credits + Priority Queue",
                    price = "$29.99",
                    isPopular = true,
                    onSelect = {
                        onPurchase(500, "Pro Studio")
                        onDismiss()
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Tier 3
                CreditTierCard(
                    title = "Enterprise Unlimited",
                    credits = "2,000 Credits + 4K ProRes",
                    price = "$79.99",
                    isPopular = false,
                    onSelect = {
                        onPurchase(2000, "Enterprise Unlimited")
                        onDismiss()
                    }
                )
            }
        }
    }
}

@Composable
fun CreditTierCard(
    title: String,
    credits: String,
    price: String,
    isPopular: Boolean,
    onSelect: () -> Unit
) {
    val borderColor = if (isPopular) PrimaryNeonViolet else DarkSurfaceVariant
    val containerBg = if (isPopular) DarkSurfaceVariant else Color(0xFF10121A)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = if (isPopular) 2.dp else 1.dp, color = borderColor, shape = RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerBg),
        onClick = onSelect
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    if (isPopular) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(PrimaryNeonViolet.copy(alpha = 0.2f))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "POPULAR",
                                style = MaterialTheme.typography.labelSmall,
                                color = PrimaryNeonViolet,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = credits,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SecondaryCyan
                )
            }

            Button(
                onClick = onSelect,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isPopular) PrimaryNeonViolet else Color(0xFF2A2E43)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = price, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
