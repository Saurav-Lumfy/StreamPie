package com.Lumfy.streampie.ui.theme.settings

import androidx.lifecycle.ViewModel
import com.Lumfy.streampie.model.* // Points to your model folder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SettingsViewModel : ViewModel() {

    private val _settings = MutableStateFlow(StreamSettings())
    val settings: StateFlow<StreamSettings> = _settings.asStateFlow()

    fun setVideoEncoder(encoder: VideoEncoder) =
        _settings.update { it.copy(videoEncoder = encoder) }

    fun setAudioEncoder(encoder: AudioEncoder) =
        _settings.update { it.copy(audioEncoder = encoder) }

    fun setResolution(resolution: Resolution) =
        _settings.update { it.copy(resolution = resolution) }

    fun setAspectRatio(ratio: AspectRatio) =
        _settings.update { it.copy(aspectRatio = ratio) }

    fun setFrameRate(fps: FrameRate) =
        _settings.update { it.copy(frameRate = fps) }

    fun setVideoBitrate(kbps: Int) =
        _settings.update { it.copy(videoBitrateKbps = kbps.coerceIn(500, 8000)) }

    fun setAudioBitrate(kbps: Int) =
        _settings.update { it.copy(audioBitrateKbps = kbps) }

    fun setLatencyMode(mode: LatencyMode) =
        _settings.update { it.copy(latencyMode = mode) }

    fun setHardwareEncoding(enabled: Boolean) =
        _settings.update { it.copy(hardwareEncoding = enabled) }
}
