package com.Lumfy.streampie.ui.theme.settings

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Lumfy.streampie.model.*

// ─── Color tokens (dark streaming theme) ─────────────────────────────────────
object StreamTheme {
    val Background    = Color(0xFF0D0D0F)
    val Surface       = Color(0xFF1A1A1E)
    val SurfaceVariant= Color(0xFF24242A)
    val Border        = Color(0xFF2E2E38)
    val Primary       = Color(0xFFFF3B30)   // YouTube-red accent
    val PrimaryMuted  = Color(0x33FF3B30)
    val OnPrimary     = Color.White
    val TextPrimary   = Color(0xFFF2F2F7)
    val TextSecondary = Color(0xFF8E8E9A)
    val Divider       = Color(0xFF2A2A32)
    val Live          = Color(0xFF30D158)
}

// ─── Section card wrapper ─────────────────────────────────────────────────────
@Composable
fun SettingsSection(
    title: String,
    icon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(StreamTheme.Surface)
            .border(1.dp, StreamTheme.Border, RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = StreamTheme.Primary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = title.uppercase(),
                color = StreamTheme.TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.2.sp
            )
        }
        HorizontalDivider(color = StreamTheme.Divider, thickness = 0.5.dp)
        content()
    }
}

// ─── Dropdown selector ────────────────────────────────────────────────────────
@Composable
fun <T> SettingsDropdown(
    label: String,
    selected: T,
    options: List<T>,
    labelOf: (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val arrowAngle by animateFloatAsState(if (expanded) 180f else 0f, label = "arrow")

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, color = StreamTheme.TextSecondary, fontSize = 12.sp)

        Box {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(StreamTheme.SurfaceVariant)
                    .border(1.dp, StreamTheme.Border, RoundedCornerShape(10.dp))
                    .clickable { expanded = true }
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = labelOf(selected),
                    color = StreamTheme.TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Expand",
                    tint = StreamTheme.TextSecondary,
                    modifier = Modifier
                        .size(20.dp)
                        .rotate(arrowAngle)
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .background(StreamTheme.SurfaceVariant)
                    .border(1.dp, StreamTheme.Border, RoundedCornerShape(8.dp))
            ) {
                options.forEach { option ->
                    val isSelected = option == selected
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = labelOf(option),
                                color = if (isSelected) StreamTheme.Primary else StreamTheme.TextPrimary,
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        },
                        onClick = {
                            onSelect(option)
                            expanded = false
                        },
                        modifier = Modifier.background(
                            if (isSelected) StreamTheme.PrimaryMuted else Color.Transparent
                        )
                    )
                }
            }
        }
    }
}

// ─── Labelled slider ──────────────────────────────────────────────────────────
@Composable
fun LabelledSlider(
    label: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int = 0,
    valueLabel: String,
    onValueChange: (Float) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, color = StreamTheme.TextSecondary, fontSize = 12.sp)
            Text(
                valueLabel,
                color = StreamTheme.Primary,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            steps = steps,
            colors = SliderDefaults.colors(
                thumbColor = StreamTheme.Primary,
                activeTrackColor = StreamTheme.Primary,
                inactiveTrackColor = StreamTheme.Border
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// ─── Toggle row ───────────────────────────────────────────────────────────────
@Composable
fun SettingsToggleRow(
    label: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(label, color = StreamTheme.TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(subtitle, color = StreamTheme.TextSecondary, fontSize = 12.sp)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = StreamTheme.OnPrimary,
                checkedTrackColor = StreamTheme.Primary,
                uncheckedThumbColor = StreamTheme.TextSecondary,
                uncheckedTrackColor = StreamTheme.Border
            )
        )
    }
}

// ─── Chip row for small option sets ──────────────────────────────────────────
@Composable
fun <T> ChipRow(
    label: String,
    selected: T,
    options: List<T>,
    labelOf: (T) -> String,
    onSelect: (T) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, color = StreamTheme.TextSecondary, fontSize = 12.sp)
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { option ->
                val isSelected = option == selected
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) StreamTheme.PrimaryMuted else StreamTheme.SurfaceVariant)
                        .border(
                            width = 1.dp,
                            color = if (isSelected) StreamTheme.Primary else StreamTheme.Border,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable { onSelect(option) }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = labelOf(option),
                        color = if (isSelected) StreamTheme.Primary else StreamTheme.TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

// ─── Info badge ───────────────────────────────────────────────────────────────
@Composable
fun InfoBadge(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF1A1A2E))
            .border(1.dp, Color(0xFF2E2E50), RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("ℹ", color = Color(0xFF5E6AD2), fontSize = 14.sp)
        Text(text, color = StreamTheme.TextSecondary, fontSize = 12.sp, lineHeight = 17.sp)
    }
}
