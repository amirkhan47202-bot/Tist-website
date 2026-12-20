package com.example.data

data class VideoJob(
    val id: String,
    val title: String,
    val type: String, // "Text-to-Video", "Face Swap", "Audio & TTS"
    val progress: Int, // 0 to 100
    val status: JobStatus,
    val thumbnailUrl: String,
    val durationSec: Int = 10,
    val createdAt: Long = System.currentTimeMillis()
)

enum class JobStatus {
    QUEUED, PROCESSING, COMPLETED, FAILED
}

data class TemplateItem(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val prompt: String,
    val durationSec: Int,
    val aspectRatio: String,
    val style: String
)

data class GalleryItem(
    val id: String,
    val title: String,
    val duration: String,
    val resolution: String,
    val createdAt: String,
    val thumbnailUrl: String,
    val videoUrl: String,
    var hasWatermark: Boolean = true
)

data class CreditPackage(
    val id: String,
    val title: String,
    val credits: Int,
    val price: String,
    val isPopular: Boolean = false
)
