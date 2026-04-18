package com.Lumfy.streampie.model

// ─── Enumerations ────────────────────────────────────────────────────────────

enum class VideoEncoder(val label: String, val codecName: String) {
    H264("H.264 (AVC)", "video/avc"),
    H265("H.265 (HEVC)", "video/hevc"),
    VP8("VP8", "video/x-vnd.on2.vp8"),
    VP9("VP9", "video/x-vnd.on2.vp9")
}

enum class AudioEncoder(val label: String, val codecName: String) {
    AAC("AAC-LC", "audio/mp4a-latm"),
    AAC_HE("HE-AAC", "audio/mp4a-latm"),
    OPUS("Opus", "audio/opus")
}

enum class Resolution(val label: String, val width: Int, val height: Int) {
    P480("480p  (854×480)", 854, 480),
    P720("720p  (1280×720)", 1280, 720),
    P1080("1080p (1920×1080)", 1920, 1080),
    P1440("1440p (2560×1440)", 2560, 1440)
}

enum class AspectRatio(val label: String, val value: Float) {
    RATIO_16_9("16 : 9", 16f / 9f),
    RATIO_9_16("9 : 16  (Portrait)", 9f / 16f),
    RATIO_4_3("4 : 3", 4f / 3f),
    RATIO_1_1("1 : 1  (Square)", 1f)
}

enum class FrameRate(val label: String, val fps: Int) {
    FPS_15("15 fps", 15),
    FPS_24("24 fps", 24),
    FPS_30("30 fps", 30),
    FPS_60("60 fps", 60)
}

enum class LatencyMode(val label: String, val description: String) {
    NORMAL("Normal Latency", "Best stability, ~10–15 s delay"),
    LOW("Low Latency", "Reduced buffering, ~5–8 s delay"),
    ULTRA_LOW("Ultra-Low Latency", "Minimal buffer — needs strong connection")
}

// ─── Settings data class ──────────────────────────────────────────────────────

data class StreamSettings(
    val videoEncoder: VideoEncoder = VideoEncoder.H264,
    val audioEncoder: AudioEncoder = AudioEncoder.AAC,
    val resolution: Resolution = Resolution.P720,
    val aspectRatio: AspectRatio = AspectRatio.RATIO_16_9,
    val frameRate: FrameRate = FrameRate.FPS_30,
    val videoBitrateKbps: Int = 2500,        // 500 – 8000 kbps
    val audioBitrateKbps: Int = 128,         // 64 / 128 / 192 / 320
    val latencyMode: LatencyMode = LatencyMode.LOW,
    val hardwareEncoding: Boolean = true
)
