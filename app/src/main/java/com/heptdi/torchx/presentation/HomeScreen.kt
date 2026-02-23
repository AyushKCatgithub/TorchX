package com.heptdi.torchx.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashlightOff
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heptdi.torchx.model.FlashlightController

private val DarkBg = Color(0xFF0D0D0D)
private val DarkSurface = Color(0xFF1A1A1A)
private val AmberGlow = Color(0xFFFFC107)
private val WarmWhite = Color(0xFFFFF8E1)
private val SubtleGray = Color(0xFF2A2A2A)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var isOn by rememberSaveable { mutableStateOf(false) }

    val controller = remember { FlashlightController(context) }

    val scale by animateFloatAsState(
        targetValue = if (isOn) 1.12f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "scale"
    )

    val glowAlpha by animateFloatAsState(
        targetValue = if (isOn) 0.35f else 0f,
        animationSpec = tween(600),
        label = "glow"
    )

    val buttonColor by animateColorAsState(
        targetValue = if (isOn) AmberGlow else SubtleGray,
        animationSpec = tween(400),
        label = "buttonColor"
    )

    val iconTint by animateColorAsState(
        targetValue = if (isOn) DarkBg else Color.White.copy(alpha = 0.7f),
        animationSpec = tween(400),
        label = "iconTint"
    )

    val elevation by animateDpAsState(
        targetValue = if (isOn) 24.dp else 6.dp,
        animationSpec = tween(400),
        label = "elevation"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        if (glowAlpha > 0f) {
            Box(
                modifier = Modifier
                    .size(320.dp)
                    .align(Alignment.Center)
                    .drawBehind {
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    AmberGlow.copy(alpha = glowAlpha),
                                    AmberGlow.copy(alpha = glowAlpha * 0.4f),
                                    Color.Transparent
                                )
                            )
                        )
                    }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            IconButton(
                onClick = {
                    isOn = !isOn
                    if (isOn) {
                        controller.setStrength(1)
                    } else {
                        controller.turnOff()
                    }
                },
                modifier = Modifier
                    .size(130.dp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                    }
                    .shadow(
                        elevation = elevation,
                        shape = CircleShape,
                        ambientColor = if (isOn) AmberGlow else Color.Black,
                        spotColor = if (isOn) AmberGlow else Color.Black
                    )
                    .background(
                        color = buttonColor,
                        shape = CircleShape
                    )
            ) {
                Crossfade(
                    targetState = isOn,
                    animationSpec = tween(300),
                    label = "icon"
                ) { state ->
                    Icon(
                        imageVector = if (state)
                            Icons.Default.FlashlightOn
                        else
                            Icons.Default.FlashlightOff,
                        contentDescription = if (state) "Turn off" else "Turn on",
                        tint = iconTint,
                        modifier = Modifier.size(52.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = if (isOn) "ON" else "OFF",
                color = if (isOn) AmberGlow else Color.Gray,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(40.dp))
            AnimatedVisibility(
                visible = isOn && (controller.maxStrengthLevel ?: 0) > 1,
                enter = fadeIn(tween(300)) + expandVertically(tween(400)),
                exit = fadeOut(tween(200)) + shrinkVertically(tween(300))
            ) {
                FlashlightWithIntensity(
                    controller = controller,
                    isOn = isOn
                )
            }
        }
    }
}
