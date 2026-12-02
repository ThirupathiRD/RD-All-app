package com.example.model

object AppRoutes {
    const val ROUTE_HOME = "home"
    const val ROUTE_VOICE_STUDIO = "voice_studio"
    const val ROUTE_GAMING_HUB = "gaming_hub"
    const val ROUTE_MEDIA_STUDIO = "media_studio"
    const val ROUTE_DEVELOPER_HUB = "developer_hub"
}

enum class StudioSection(
    val route: String,
    val title: String,
    val shortLabel: String,
    val tagline: String,
    val metricLabel: String,
    val testTag: String,
    val navTestTag: String,
    val usesBlueAccent: Boolean,
) {
    VOICE_STUDIO(
        route = AppRoutes.ROUTE_VOICE_STUDIO,
        title = "Voice Studio",
        shortLabel = "Voice",
        tagline = "Vocal presets, spatial EQ & sample booth",
        metricLabel = "4 Presets",
        testTag = "card_voice_studio",
        navTestTag = "nav_voice_studio",
        usesBlueAccent = false,
    ),
    GAMING_HUB(
        route = AppRoutes.ROUTE_GAMING_HUB,
        title = "Gaming Hub",
        shortLabel = "Gaming",
        tagline = "Performance profiles & sample game deck",
        metricLabel = "120 FPS",
        testTag = "card_gaming_hub",
        navTestTag = "nav_gaming_hub",
        usesBlueAccent = true,
    ),
    MEDIA_STUDIO(
        route = AppRoutes.ROUTE_MEDIA_STUDIO,
        title = "Media Studio",
        shortLabel = "Media",
        tagline = "Timeline drafts, LUTs & audio stems",
        metricLabel = "3 Drafts",
        testTag = "card_media_studio",
        navTestTag = "nav_media_studio",
        usesBlueAccent = false,
    ),
    DEVELOPER_HUB(
        route = AppRoutes.ROUTE_DEVELOPER_HUB,
        title = "Developer Hub",
        shortLabel = "Dev",
        tagline = "Sample utilities, snippets & build checks",
        metricLabel = "v1.0 Ready",
        testTag = "card_developer_hub",
        navTestTag = "nav_developer_hub",
        usesBlueAccent = true,
    ),
}

data class VoicePreset(
    val id: String,
    val name: String,
    val profile: String,
    val clarityDb: String,
)

data class VoiceSampleTrack(
    val id: String,
    val title: String,
    val duration: String,
    val format: String,
)

enum class GamingPerformanceMode(
    val label: String,
    val fpsTarget: String,
    val latencyLabel: String,
) {
    BALANCED(label = "Balanced", fpsTarget = "60 FPS", latencyLabel = "18 ms"),
    TURBO(label = "Lynx Turbo", fpsTarget = "90 FPS", latencyLabel = "11 ms"),
    ULTRA(label = "Overdrive", fpsTarget = "120 FPS", latencyLabel = "7 ms"),
}

data class GameSampleItem(
    val id: String,
    val title: String,
    val genre: String,
    val status: String,
    val lastPlayed: String,
)

enum class MediaCategory(val label: String) {
    ALL("All"),
    VIDEO("Video"),
    AUDIO("Audio"),
    MOTION("Motion"),
}

data class MediaProjectSample(
    val id: String,
    val title: String,
    val category: MediaCategory,
    val resolutionOrFormat: String,
    val duration: String,
)

data class DevToolSample(
    val id: String,
    val name: String,
    val description: String,
    val statusBadge: String,
)

data class DevSnippetSample(
    val id: String,
    val title: String,
    val language: String,
    val code: String,
)
