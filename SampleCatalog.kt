package com.example.data

import com.example.model.DevSnippetSample
import com.example.model.DevToolSample
import com.example.model.GameSampleItem
import com.example.model.MediaCategory
import com.example.model.MediaProjectSample
import com.example.model.VoicePreset
import com.example.model.VoiceSampleTrack

object SampleCatalog {

    val voicePresets = listOf(
        VoicePreset("vp_1", "Podcast Crisp", "Warm Low-End • De-Esser", "+4.2 dB"),
        VoicePreset("vp_2", "Studio Broadcast", "Balanced Compression • Air", "+2.8 dB"),
        VoicePreset("vp_3", "Cyber Narration", "Deep Sub • Spatial Reverb", "+5.0 dB"),
        VoicePreset("vp_4", "Clean Acoustic", "Flat Reference • Low Noise", "0.0 dB"),
    )

    val voiceSamples = listOf(
        VoiceSampleTrack("vt_1", "Intro Bumper — Lynx Suite", "00:34", "WAV 48kHz"),
        VoiceSampleTrack("vt_2", "Trailer Voiceover Draft", "01:18", "FLAC 24-bit"),
        VoiceSampleTrack("vt_3", "Character Dialogue Take 03", "00:52", "WAV 48kHz"),
    )

    val sampleGames = listOf(
        GameSampleItem("gm_1", "Neon Drift: Apex", "Arcade Racer", "Optimized", "Sample Profile"),
        GameSampleItem("gm_2", "Void Striker IX", "Sci-Fi Tactical", "Ready", "Sample Profile"),
        GameSampleItem("gm_3", "Cyber Arena Blitz", "Competitive Arena", "120Hz Ready", "Sample Profile"),
        GameSampleItem("gm_4", "Starfall Chronicles", "Action RPG", "Balanced", "Sample Profile"),
    )

    val mediaProjects = listOf(
        MediaProjectSample("md_1", "Lynx Launch Teaser", MediaCategory.VIDEO, "4K • 60fps", "01:45"),
        MediaProjectSample("md_2", "Midnight Synth Stem", MediaCategory.AUDIO, "24-bit WAV", "03:12"),
        MediaProjectSample("md_3", "NeonHUD Title Pack", MediaCategory.MOTION, "1080p Alpha", "00:18"),
        MediaProjectSample("md_4", "Showcase Reel Cut", MediaCategory.VIDEO, "4K • HDR", "02:30"),
    )

    val devTools = listOf(
        DevToolSample("dv_1", "Compose Inspector", "Layout bounds & recomposition preview", "Active"),
        DevToolSample("dv_2", "Theme Token Matrix", "Black • Purple • Blue • White palette", "Synced"),
        DevToolSample("dv_3", "JSON Schema Sandbox", "Sample payload formatter & validator", "Ready"),
    )

    val devSnippets = listOf(
        DevSnippetSample(
            id = "sn_1",
            title = "StateFlow ViewModel Pattern",
            language = "Kotlin",
            code = """
val uiState: StateFlow<StudioState> =
    _state.asStateFlow()
            """.trimIndent(),
        ),
        DevSnippetSample(
            id = "sn_2",
            title = "Edge-to-Edge Compose Host",
            language = "Kotlin",
            code = """
enableEdgeToEdge()
setContent { RdLynxTheme { RdLynxApp() } }
            """.trimIndent(),
        ),
    )
}
