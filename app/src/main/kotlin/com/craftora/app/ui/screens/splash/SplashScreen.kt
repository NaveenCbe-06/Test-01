package com.craftora.app.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.craftora.app.ui.components.CraftoraBrandMark
import com.craftora.app.ui.theme.CraftoraTheme
import com.craftora.app.ui.theme.CraftoraThemeTokens
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val SPLASH_DISPLAY_MS = 1800L

/**
 * Branded Craftora splash screen with original emblem, serif wordmark,
 * earthy atmospheric gradient, entrance animations, and smooth navigation to Home.
 */
@Composable
fun SplashScreen(
    onFinished: () -> Unit,
    modifier: Modifier = Modifier,
    autoNavigate: Boolean = true
) {
    val emblemAlpha = remember { Animatable(0f) }
    val emblemScale = remember { Animatable(0.84f) }
    val wordmarkAlpha = remember { Animatable(0f) }
    val lineProgress = remember { Animatable(0f) }
    val footerAlpha = remember { Animatable(0f) }
    var hasNavigated by remember { mutableStateOf(false) }
    val finishOnce: () -> Unit = {
        if (!hasNavigated) {
            hasNavigated = true
            onFinished()
        }
    }

    LaunchedEffect(Unit) {
        launch {
            emblemAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing)
            )
        }
        launch {
            emblemScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        launch {
            delay(220L)
            wordmarkAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing)
            )
        }
        launch {
            delay(360L)
            lineProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing)
            )
        }
        launch {
            delay(500L)
            footerAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing)
            )
        }
        if (autoNavigate) {
            delay(SPLASH_DISPLAY_MS)
            finishOnce()
        }
    }

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            CraftoraThemeTokens.colors.heroEnd,
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.background
        )
    )
    val glowBrush = Brush.radialGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
            Color.Transparent
        )
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = finishOnce
            )
            .safeDrawingPadding()
            .padding(horizontal = CraftoraThemeTokens.spacing.xxl)
    ) {
        // Centered ambient radial glow behind emblem
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .width(260.dp)
                .height(260.dp)
                .background(glowBrush)
        )

        // Core brand lockup
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CraftoraBrandMark(
                size = 104.dp,
                modifier = Modifier
                    .alpha(emblemAlpha.value)
                    .scale(emblemScale.value)
            )

            Spacer(modifier = Modifier.height(CraftoraThemeTokens.spacing.xxl))

            Text(
                text = "CRAFTORA",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 34.sp,
                    lineHeight = 40.sp,
                    letterSpacing = 6.sp
                ),
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(wordmarkAlpha.value)
            )

            Spacer(modifier = Modifier.height(CraftoraThemeTokens.spacing.md))

            // Expanding earthy terracotta/ochre hairline accent
            Box(
                modifier = Modifier
                    .width((96f * lineProgress.value).dp)
                    .height(2.dp)
                    .clip(RoundedCornerShape(1.dp))
                    .background(MaterialTheme.colorScheme.secondary)
            )

            Spacer(modifier = Modifier.height(CraftoraThemeTokens.spacing.md))

            Text(
                text = "India's Living Craft Heritage",
                style = MaterialTheme.typography.bodyLarge.copy(
                    letterSpacing = 0.6.sp
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(wordmarkAlpha.value)
            )
        }

        // Subtle footer provenance label
        Text(
            text = "HANDCRAFTED STORIES • REGIONAL ATLAS",
            style = MaterialTheme.typography.labelSmall.copy(
                letterSpacing = 1.8.sp
            ),
            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.85f),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = CraftoraThemeTokens.spacing.xxl)
                .alpha(footerAlpha.value)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenDarkPreview() {
    CraftoraTheme(darkTheme = true) {
        SplashScreen(onFinished = {}, autoNavigate = false)
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenLightPreview() {
    CraftoraTheme(darkTheme = false) {
        SplashScreen(onFinished = {}, autoNavigate = false)
    }
}
