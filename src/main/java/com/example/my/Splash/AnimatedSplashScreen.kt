package com.example.my.Splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun AnimatedSplashScreen(
    onFinish: () -> Unit
) {

    val scale = remember { Animatable(0.6f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {

        // 🔥 Fade in + zoom in (sync)
        alpha.animateTo(
            1f,
            animationSpec = tween(800)
        )

        scale.animateTo(
            1.2f,
            animationSpec = tween(
                durationMillis = 1200,
                easing = EaseOutCubic
            )
        )

        // 🔥 zoom settle
        scale.animateTo(
            1f,
            animationSpec = tween(500)
        )

        delay(400)

        // 🔥 fade out
        alpha.animateTo(
            0f,
            animationSpec = tween(400)
        )

        onFinish()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {

        // 🔥 glow / blur effect (Netflix feel)
        Box(
            modifier = Modifier
                .size(220.dp)
                .scale(scale.value * 1.15f)
                .alpha(alpha.value * 0.25f)
                .background(Color.Red.copy(alpha = 0.2f))
        )

        // 🔥 MAIN LOGO
        Text(
            text = "MY TV",
            color = Color.Red,
            modifier = Modifier
                .scale(scale.value)
                .alpha(alpha.value),
            style = MaterialTheme.typography.headlineLarge
        )
    }
}