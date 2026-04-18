package com.Lumfy.streampie.ui.theme.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border       // <--- Added
import androidx.compose.foundation.clickable    // <--- Added
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape // <--- Added for the Latency Selector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Specific Lifecycle Imports
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.Lumfy.streampie.model.*

// ─────────────────────────────────────────────────────────────────────────────
//  SettingsScreen
// ─────────────────────────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onSave: (StreamSettings) -> Unit,
    viewModel: SettingsViewModel = viewModel()
) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = StreamTheme.Background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Stream Settings",
                            color = StreamTheme.TextPrimary,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Configure encoder & quality",
                            color = StreamTheme.TextSecondary,
                            fontSize = 12.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = StreamTheme.TextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = StreamTheme.Background
                )
            )
        },
        bottomBar = {
            // ── Save button ──────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, StreamTheme.Background),
                            startY = 0f,
                            endY = 80f
                        )
                    )
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Button(
                    onClick = { onSave(settings) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StreamTheme.Primary,
                        contentColor = StreamTheme.OnPrimary
                    ),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Save Settings", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ── 1. VIDEO ENCODER ─────────────────────────────────────────────
            SettingsSection(title = "Video Encoder", icon = Icons.Default.Videocam) {

                SettingsDropdown(
                    label = "Codec",
                    selected = settings.videoEncoder,
                    options = VideoEncoder.entries,
                    labelOf = { it.label },
                    onSelect = viewModel::setVideoEncoder
                )

                if (settings.videoEncoder == VideoEncoder.H265) {
                    InfoBadge("H.265 requires API 21+ and hardware support. Some devices may fall back to H.264.")
                }

                SettingsToggleRow(
                    label = "Hardware Encoding",
                    subtitle = "Uses device GPU — lower CPU & battery usage",
                    checked = settings.hardwareEncoding,
                    onCheckedChange = viewModel::setHardwareEncoding
                )
            }

            // ── 2. AUDIO ENCODER ─────────────────────────────────────────────
            SettingsSection(title = "Audio Encoder", icon = Icons.Default.Mic) {

                SettingsDropdown(
                    label = "Codec",
                    selected = settings.audioEncoder,
                    options = AudioEncoder.entries,
                    labelOf = { it.label },
                    onSelect = viewModel::setAudioEncoder
                )

                ChipRow(
                    label = "Audio Bitrate",
                    selected = settings.audioBitrateKbps,
                    options = listOf(64, 96, 128, 192, 320),
                    labelOf = { "${it}k" },
                    onSelect = viewModel::setAudioBitrate
                )
            }

            // ── 3. VIDEO QUALITY ─────────────────────────────────────────────
            SettingsSection(title = "Video Quality", icon = Icons.Default.HighQuality) {

                SettingsDropdown(
                    label = "Resolution",
                    selected = settings.resolution,
                    options = Resolution.entries,
                    labelOf = { it.label },
                    onSelect = viewModel::setResolution
                )

                SettingsDropdown(
                    label = "Aspect Ratio",
                    selected = settings.aspectRatio,
                    options = AspectRatio.entries,
                    labelOf = { it.label },
                    onSelect = viewModel::setAspectRatio
                )

                ChipRow(
                    label = "Frame Rate",
                    selected = settings.frameRate,
                    options = FrameRate.entries,
                    labelOf = { it.label },
                    onSelect = viewModel::setFrameRate
                )
            }

            // ── 4. BITRATE ───────────────────────────────────────────────────
            SettingsSection(title = "Video Bitrate", icon = Icons.Default.Speed) {

                LabelledSlider(
                    label = "Bitrate",
                    value = settings.videoBitrateKbps.toFloat(),
                    valueRange = 500f..8000f,
                    steps = 29,          // steps between 500 and 8000 in ~250 kbps jumps
                    valueLabel = "${settings.videoBitrateKbps} kbps",
                    onValueChange = { viewModel.setVideoBitrate(it.toInt()) }
                )

                // Recommended bitrate hint
                val hint = when {
                    settings.resolution == Resolution.P1080 && settings.frameRate.fps >= 60 ->
                        "Recommended for 1080p60: 4500 – 6000 kbps"
                    settings.resolution == Resolution.P1080 ->
                        "Recommended for 1080p30: 3000 – 4500 kbps"
                    settings.resolution == Resolution.P720 && settings.frameRate.fps >= 60 ->
                        "Recommended for 720p60: 2250 – 3500 kbps"
                    settings.resolution == Resolution.P720 ->
                        "Recommended for 720p30: 1500 – 2500 kbps"
                    settings.resolution == Resolution.P480 ->
                        "Recommended for 480p: 500 – 1000 kbps"
                    else -> "Higher bitrate = better quality, more data usage"
                }
                InfoBadge(hint)
            }

            // ── 5. LATENCY MODE ──────────────────────────────────────────────
            SettingsSection(title = "Latency Mode", icon = Icons.Default.NetworkWifi) {

                LatencyModeSelector(
                    selected = settings.latencyMode,
                    onSelect = viewModel::setLatencyMode
                )
            }

            // ── 6. SUMMARY CARD ──────────────────────────────────────────────
            SettingsSummaryCard(settings)

            Spacer(Modifier.height(80.dp)) // bottom nav breathing room
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  Latency mode — full segmented selector with descriptions
// ─────────────────────────────────────────────────────────────────────────────
@Composable
private fun LatencyModeSelector(
    selected: LatencyMode,
    onSelect: (LatencyMode) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        LatencyMode.entries.forEach { mode ->
            val isSelected = mode == selected
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (isSelected)
                            Modifier.background(StreamTheme.PrimaryMuted, androidx.compose.foundation.shape.RoundedCornerShape(10.dp))
                                .then(
                                    Modifier
                                        .border(
                                            width = 1.dp,
                                            color = StreamTheme.Primary,
                                            shape = androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
                                        )
                                )
                        else
                            Modifier.background(StreamTheme.SurfaceVariant, androidx.compose.foundation.shape.RoundedCornerShape(10.dp))
                                .then(
                                    Modifier
                                        .border(
                                            width = 1.dp,
                                            color = StreamTheme.Border,
                                            shape = androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
                                        )
                                )
                    )
                    .then(
                        Modifier.clickable { onSelect(mode) }
                    )
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                RadioButton(
                    selected = isSelected,
                    onClick = { onSelect(mode) },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = StreamTheme.Primary,
                        unselectedColor = StreamTheme.TextSecondary
                    )
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        mode.label,
                        color = if (isSelected) StreamTheme.Primary else StreamTheme.TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                    Text(
                        mode.description,
                        color = StreamTheme.TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  Summary card — quick overview of all chosen settings
// ─────────────────────────────────────────────────────────────────────────────
@Composable
private fun SettingsSummaryCard(settings: StreamSettings) {
    SettingsSection(title = "Summary", icon = Icons.Default.Summarize) {
        val rows = listOf(
            "Video" to "${settings.videoEncoder.label} · ${if (settings.hardwareEncoding) "HW" else "SW"}",
            "Audio" to "${settings.audioEncoder.label} · ${settings.audioBitrateKbps} kbps",
            "Resolution" to "${settings.resolution.label}",
            "Frame Rate" to settings.frameRate.label,
            "Aspect Ratio" to settings.aspectRatio.label,
            "Video Bitrate" to "${settings.videoBitrateKbps} kbps",
            "Latency" to settings.latencyMode.label
        )
        rows.forEach { (key, value) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(key, color = StreamTheme.TextSecondary, fontSize = 13.sp)
                Text(value, color = StreamTheme.TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
            HorizontalDivider(color = StreamTheme.Divider.copy(alpha = 0.5f), thickness = 0.5.dp)
        }
    }
}
