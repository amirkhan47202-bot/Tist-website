package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GalleryItem
import com.example.data.JobStatus
import com.example.data.TemplateItem
import com.example.data.VideoJob
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "VideoStudioViewModel"

class VideoStudioViewModel : ViewModel() {

    // Current Tab Index (0: T2V, 1: FaceSwap, 2: Audio, 3: Templates, 4: Queue, 5: Gallery)
    private val _currentTab = MutableStateFlow(0)
    val currentTab: StateFlow<Int> = _currentTab.asStateFlow()

    // Credits & Modals
    private val _creditBalance = MutableStateFlow(240)
    val creditBalance: StateFlow<Int> = _creditBalance.asStateFlow()

    private val _showPricingModal = MutableStateFlow(false)
    val showPricingModal: StateFlow<Boolean> = _showPricingModal.asStateFlow()

    private val _selectedGalleryItemForExport = MutableStateFlow<GalleryItem?>(null)
    val selectedGalleryItemForExport: StateFlow<GalleryItem?> = _selectedGalleryItemForExport.asStateFlow()

    // Text-to-Video State
    private val _prompt = MutableStateFlow("A futuristic cyberpunk city in neon rain with flying vehicles, cinematic 8k, hyper-detailed")
    val prompt: StateFlow<String> = _prompt.asStateFlow()

    private val _negativePrompt = MutableStateFlow("blurry, low quality, distorted, watermark")
    val negativePrompt: StateFlow<String> = _negativePrompt.asStateFlow()

    private val _aspectRatio = MutableStateFlow("16:9")
    val aspectRatio: StateFlow<String> = _aspectRatio.asStateFlow()

    private val _durationSec = MutableStateFlow(10)
    val durationSec: StateFlow<Int> = _durationSec.asStateFlow()

    private val _stylePreset = MutableStateFlow("Cinematic")
    val stylePreset: StateFlow<String> = _stylePreset.asStateFlow()

    private val _cameraMotion = MutableStateFlow("Orbit")
    val cameraMotion: StateFlow<String> = _cameraMotion.asStateFlow()

    private val _isEnhancingPrompt = MutableStateFlow(false)
    val isEnhancingPrompt: StateFlow<Boolean> = _isEnhancingPrompt.asStateFlow()

    // Face Swap State
    private val _sourceVideoName = MutableStateFlow("Cyberpunk Street Walk (10s)")
    val sourceVideoName: StateFlow<String> = _sourceVideoName.asStateFlow()

    private val _sourceFaceName = MutableStateFlow("Hero Portrait 01.jpg")
    val sourceFaceName: StateFlow<String> = _sourceFaceName.asStateFlow()

    private val _blendStrength = MutableStateFlow(0.85f)
    val blendStrength: StateFlow<Float> = _blendStrength.asStateFlow()

    private val _featheredMask = MutableStateFlow(true)
    val featheredMask: StateFlow<Boolean> = _featheredMask.asStateFlow()

    // Audio & Voiceover State
    private val _voicePersona = MutableStateFlow("Cinematic Narrator (Deep Baritone)")
    val voicePersona: StateFlow<String> = _voicePersona.asStateFlow()

    private val _ttsText = MutableStateFlow("In a world dominated by neon and shadows, one network survived...")
    val ttsText: StateFlow<String> = _ttsText.asStateFlow()

    private val _backgroundSfx = MutableStateFlow("Cyberpunk Synth & Heavy Rain")
    val backgroundSfx: StateFlow<String> = _backgroundSfx.asStateFlow()

    private val _lipSyncEnabled = MutableStateFlow(true)
    val lipSyncEnabled: StateFlow<Boolean> = _lipSyncEnabled.asStateFlow()

    // Job Queue
    private val _jobs = MutableStateFlow<List<VideoJob>>(
        listOf(
            VideoJob(
                id = "job_1",
                title = "Cyberpunk Neon Chase",
                type = "Text-to-Video",
                progress = 100,
                status = JobStatus.COMPLETED,
                thumbnailUrl = "https://picsum.photos/seed/cyber/300/200",
                durationSec = 10
            ),
            VideoJob(
                id = "job_2",
                title = "Hero Face Swap Sequence",
                type = "Face Swap",
                progress = 45,
                status = JobStatus.PROCESSING,
                thumbnailUrl = "https://picsum.photos/seed/faceswap/300/200",
                durationSec = 15
            )
        )
    )
    val jobs: StateFlow<List<VideoJob>> = _jobs.asStateFlow()

    // Gallery Items
    private val _galleryItems = MutableStateFlow<List<GalleryItem>>(
        listOf(
            GalleryItem(
                id = "gal_1",
                title = "Cyberpunk Neon Chase",
                duration = "0:10",
                resolution = "4K 60fps",
                createdAt = "2 mins ago",
                thumbnailUrl = "https://picsum.photos/seed/cyber/400/300",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
                hasWatermark = true
            ),
            GalleryItem(
                id = "gal_2",
                title = "Cosmic Nebula Flyby",
                duration = "0:15",
                resolution = "1080p",
                createdAt = "1 hour ago",
                thumbnailUrl = "https://picsum.photos/seed/space/400/300",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
                hasWatermark = false
            ),
            GalleryItem(
                id = "gal_3",
                title = "Sci-Fi Mech Prototype",
                duration = "0:08",
                resolution = "4K 60fps",
                createdAt = "3 hours ago",
                thumbnailUrl = "https://picsum.photos/seed/mech/400/300",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
                hasWatermark = true
            )
        )
    )
    val galleryItems: StateFlow<List<GalleryItem>> = _galleryItems.asStateFlow()

    // Templates
    val templates = listOf(
        TemplateItem(
            id = "t_1",
            title = "Sci-Fi Cinematic Trailer",
            description = "Epic sweeping camera over futuristic cityscape with volumetric lighting.",
            category = "Sci-Fi",
            prompt = "Epic cinematic trailer establishing shot, futuristic metropolis, flying vehicles, volumetric fog, dramatic lighting, 8k",
            durationSec = 15,
            aspectRatio = "16:9",
            style = "Cinematic"
        ),
        TemplateItem(
            id = "t_2",
            title = "Luxury Product Showcase",
            description = "Sleek 3D rotating studio shot with soft reflections and premium shadows.",
            category = "Commercial",
            prompt = "Luxury product commercial, minimalist dark studio, soft studio lighting, metallic reflections, 4k ultra HD",
            durationSec = 10,
            aspectRatio = "9:16",
            style = "3D Render"
        ),
        TemplateItem(
            id = "t_3",
            title = "Anime Action Speed Dash",
            description = "High energy Japanese anime style combat with dynamic speed lines and glow.",
            category = "Anime",
            prompt = "Dynamic anime action sequence, character dashing through cherry blossom petals, vibrant cel shading, epic lighting",
            durationSec = 10,
            aspectRatio = "16:9",
            style = "Anime"
        ),
        TemplateItem(
            id = "t_4",
            title = "Dreamy Aesthetic Portrait",
            description = "Soft focus golden hour lighting with cinematic film grain and lens flare.",
            category = "Social",
            prompt = "Dreamy aesthetic portrait, golden hour sunset, cinematic film grain, warm bokeh, slow motion pan",
            durationSec = 10,
            aspectRatio = "9:16",
            style = "Photorealistic"
        )
    )

    // Firebase AI model for prompt enhancement
    private val aiModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.MINIMAL
                }
            }
        )
    }

    fun switchTab(tabIndex: Int) {
        _currentTab.value = tabIndex
    }

    fun updatePrompt(newPrompt: String) {
        _prompt.value = newPrompt
    }

    fun updateNegativePrompt(newNeg: String) {
        _negativePrompt.value = newNeg
    }

    fun updateAspectRatio(ratio: String) {
        _aspectRatio.value = ratio
    }

    fun updateDuration(duration: Int) {
        _durationSec.value = duration
    }

    fun updateStyle(style: String) {
        _stylePreset.value = style
    }

    fun updateCameraMotion(motion: String) {
        _cameraMotion.value = motion
    }

    fun updateBlendStrength(strength: Float) {
        _blendStrength.value = strength
    }

    fun toggleFeatheredMask() {
        _featheredMask.value = !_featheredMask.value
    }

    fun setPricingModalVisible(visible: Boolean) {
        _showPricingModal.value = visible
    }

    fun setExportModalItem(item: GalleryItem?) {
        _selectedGalleryItemForExport.value = item
    }

    fun addCredits(amount: Int) {
        _creditBalance.value += amount
    }

    fun toggleWatermark(itemId: String) {
        _galleryItems.value = _galleryItems.value.map {
            if (it.id == itemId) it.copy(hasWatermark = !it.hasWatermark) else it
        }
    }

    fun applyTemplate(template: TemplateItem) {
        _prompt.value = template.prompt
        _aspectRatio.value = template.aspectRatio
        _durationSec.value = template.durationSec
        _stylePreset.value = template.style
        _currentTab.value = 0 // Switch to Text-to-Video
    }

    // Enhance prompt with Gemini AI
    fun enhancePromptWithGemini() {
        if (_isEnhancingPrompt.value) return
        viewModelScope.launch {
            _isEnhancingPrompt.value = true
            try {
                val currentText = _prompt.value
                val enhancedPrompt = aiModel.generateContent(
                    "You are an expert AI video director. Rewrite and expand the following short video prompt into a highly descriptive, cinematic prompt optimized for AI video generators (include lighting, camera motion, atmosphere, style details). Keep it under 60 words, no quotes: '$currentText'"
                ).text
                if (!enhancedPrompt.isNullOrBlank()) {
                    _prompt.value = enhancedPrompt.trim().removeSurrounding("\"")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Failed to enhance prompt with Gemini", e)
            } finally {
                _isEnhancingPrompt.value = false
            }
        }
    }

    // Generate video job
    fun startVideoGeneration(title: String, type: String) {
        if (_creditBalance.value < 20) {
            _showPricingModal.value = true
            return
        }
        _creditBalance.value -= 20

        val newJobId = "job_" + UUID.randomUUID().toString().take(6)
        val newJob = VideoJob(
            id = newJobId,
            title = title,
            type = type,
            progress = 5,
            status = JobStatus.PROCESSING,
            thumbnailUrl = "https://picsum.photos/seed/${newJobId}/300/200",
            durationSec = _durationSec.value
        )

        _jobs.value = listOf(newJob) + _jobs.value
        _currentTab.value = 4 // Switch to Queue tab

        // Simulate async progress
        viewModelScope.launch {
            for (p in 20..100 step 25) {
                delay(1200)
                _jobs.value = _jobs.value.map { job ->
                    if (job.id == newJobId) {
                        job.copy(progress = p, status = if (p == 100) JobStatus.COMPLETED else JobStatus.PROCESSING)
                    } else job
                }
            }

            // When completed, add to gallery
            if (type == "Text-to-Video" || type == "Face Swap") {
                val newGalleryItem = GalleryItem(
                    id = "gal_" + System.currentTimeMillis(),
                    title = title,
                    duration = "0:${_durationSec.value}",
                    resolution = "${_aspectRatio.value} 4K",
                    createdAt = "Just now",
                    thumbnailUrl = "https://picsum.photos/seed/${newJobId}/400/300",
                    videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
                    hasWatermark = true
                )
                _galleryItems.value = listOf(newGalleryItem) + _galleryItems.value
            }
        }
    }

    fun cancelJob(jobId: String) {
        _jobs.value = _jobs.value.map {
            if (it.id == jobId) it.copy(status = JobStatus.FAILED) else it
        }
    }
}
