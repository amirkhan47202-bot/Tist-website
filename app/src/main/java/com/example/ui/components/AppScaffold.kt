package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.dialogs.ExportShareDialog
import com.example.ui.dialogs.PricingModal
import com.example.ui.tabs.*
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.PrimaryNeonViolet
import com.example.ui.theme.SecondaryCyan
import com.example.viewmodel.VideoStudioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuraVideoMainScreen(
    viewModel: VideoStudioViewModel = viewModel()
) {
    val currentTab by viewModel.currentTab.collectAsState()
    val creditBalance by viewModel.creditBalance.collectAsState()
    val showPricingModal by viewModel.showPricingModal.collectAsState()
    val exportItem by viewModel.selectedGalleryItemForExport.collectAsState()

    // Text-to-Video state
    val prompt by viewModel.prompt.collectAsState()
    val negativePrompt by viewModel.negativePrompt.collectAsState()
    val aspectRatio by viewModel.aspectRatio.collectAsState()
    val durationSec by viewModel.durationSec.collectAsState()
    val stylePreset by viewModel.stylePreset.collectAsState()
    val cameraMotion by viewModel.cameraMotion.collectAsState()
    val isEnhancing by viewModel.isEnhancingPrompt.collectAsState()

    // Face Swap state
    val sourceVideoName by viewModel.sourceVideoName.collectAsState()
    val sourceFaceName by viewModel.sourceFaceName.collectAsState()
    val blendStrength by viewModel.blendStrength.collectAsState()
    val featheredMask by viewModel.featheredMask.collectAsState()

    // Audio state
    val voicePersona by viewModel.voicePersona.collectAsState()
    val ttsText by viewModel.ttsText.collectAsState()
    val backgroundSfx by viewModel.backgroundSfx.collectAsState()
    val lipSyncEnabled by viewModel.lipSyncEnabled.collectAsState()

    // Queue & Gallery
    val jobs by viewModel.jobs.collectAsState()
    val galleryItems by viewModel.galleryItems.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(PrimaryNeonViolet),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.Default.Movie, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "AuraVideo AI",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 20.sp
                        )
                    }
                },
                actions = {
                    // Credits Badge / Button
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(DarkSurfaceVariant)
                            .clickable { viewModel.setPricingModalVisible(true) }
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.WorkspacePremium, contentDescription = null, tint = SecondaryCyan, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "$creditBalance Credits",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkSurface)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = DarkSurface,
                tonalElevation = 8.dp
            ) {
                val tabs = listOf(
                    Triple(0, "Create", Icons.Default.Create),
                    Triple(1, "FaceSwap", Icons.Default.Face),
                    Triple(2, "Audio", Icons.Default.Audiotrack),
                    Triple(3, "Templates", Icons.Default.Style),
                    Triple(4, "Queue", Icons.Default.HourglassTop),
                    Triple(5, "Gallery", Icons.Default.VideoLibrary)
                )

                tabs.forEach { (index, label, icon) ->
                    NavigationBarItem(
                        selected = currentTab == index,
                        onClick = { viewModel.switchTab(index) },
                        icon = { Icon(imageVector = icon, contentDescription = label) },
                        label = { Text(label, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryNeonViolet,
                            selectedTextColor = PrimaryNeonViolet,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = DarkSurfaceVariant
                        )
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                0 -> TextToVideoScreen(
                    prompt = prompt,
                    negativePrompt = negativePrompt,
                    aspectRatio = aspectRatio,
                    durationSec = durationSec,
                    stylePreset = stylePreset,
                    cameraMotion = cameraMotion,
                    isEnhancing = isEnhancing,
                    onPromptChange = { viewModel.updatePrompt(it) },
                    onNegativePromptChange = { viewModel.updateNegativePrompt(it) },
                    onAspectRatioChange = { viewModel.updateAspectRatio(it) },
                    onDurationChange = { viewModel.updateDuration(it) },
                    onStyleChange = { viewModel.updateStyle(it) },
                    onCameraMotionChange = { viewModel.updateCameraMotion(it) },
                    onEnhancePrompt = { viewModel.enhancePromptWithGemini() },
                    onGenerate = { viewModel.startVideoGeneration(prompt.take(24) + "...", "Text-to-Video") }
                )
                1 -> FaceSwapScreen(
                    sourceVideoName = sourceVideoName,
                    sourceFaceName = sourceFaceName,
                    blendStrength = blendStrength,
                    featheredMask = featheredMask,
                    onBlendStrengthChange = { viewModel.updateBlendStrength(it) },
                    onToggleFeatheredMask = { viewModel.toggleFeatheredMask() },
                    onGenerateFaceSwap = { viewModel.startVideoGeneration("Face Swap Sequence", "Face Swap") }
                )
                2 -> AudioStudioScreen(
                    voicePersona = voicePersona,
                    ttsText = ttsText,
                    backgroundSfx = backgroundSfx,
                    lipSyncEnabled = lipSyncEnabled,
                    onTtsTextChange = {},
                    onGenerateAudio = { viewModel.startVideoGeneration("Voiceover Track", "Audio & TTS") }
                )
                3 -> TemplatesScreen(
                    templates = viewModel.templates,
                    onUseTemplate = { template -> viewModel.applyTemplate(template) }
                )
                4 -> JobQueueScreen(
                    jobs = jobs,
                    onCancelJob = { viewModel.cancelJob(it) }
                )
                5 -> GalleryScreen(
                    galleryItems = galleryItems,
                    onOpenExport = { viewModel.setExportModalItem(it) }
                )
            }

            // Pricing Modal Dialog
            if (showPricingModal) {
                PricingModal(
                    onDismiss = { viewModel.setPricingModalVisible(false) },
                    onPurchase = { amount, title -> viewModel.addCredits(amount) }
                )
            }

            // Export & Share Dialog
            exportItem?.let { item ->
                ExportShareDialog(
                    item = item,
                    onDismiss = { viewModel.setExportModalItem(null) },
                    onToggleWatermark = { viewModel.toggleWatermark(it) }
                )
            }
        }
    }
}
