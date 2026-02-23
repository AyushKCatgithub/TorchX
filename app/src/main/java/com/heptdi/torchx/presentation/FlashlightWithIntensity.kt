package com.heptdi.torchx.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heptdi.torchx.model.FlashlightController

@Composable
fun FlashlightWithIntensity(
    controller: FlashlightController,
    isOn: Boolean
) {
    var sliderPosition by remember { mutableFloatStateOf(1f) }
    val maxLevel = controller.maxStrengthLevel ?: 1

    val accentColor = Color(0xFFFFC107)
    val dimAccent = Color(0x80FFC107)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Brightness",
            color = if (isOn) accentColor else Color.Gray,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Slider(
            value = sliderPosition,
            onValueChange = {
                sliderPosition = it
                controller.setStrength(it.toInt())
            },
            valueRange = 1f..maxLevel.toFloat(),
            steps = (maxLevel - 2).coerceAtLeast(0),
            colors = SliderDefaults.colors(
                thumbColor = accentColor,
                activeTrackColor = accentColor,
                inactiveTrackColor = dimAccent,
                activeTickColor = Color.Transparent,
                inactiveTickColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "${sliderPosition.toInt()} / $maxLevel",
            color = if (isOn) Color.White.copy(alpha = 0.7f) else Color.Gray,
            fontSize = 12.sp
        )
    }
}