package com.byteblox.app.ui.theme

import android.graphics.BlurMaskFilter
import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Extruded (convex) Neumorphic shadow & soft surface modifier.
 * Works across both Dark Mode and Light Mode using calibrated top-left highlights
 * and bottom-right deep shadows.
 */
fun Modifier.neumorphicRaised(
    cornerRadius: Dp = 22.dp,
    elevation: Dp = 6.dp,
    surfaceColor: Color? = null,
    accentColor: Color? = null,
    pressed: Boolean = false
): Modifier = composed {
    val palette = LocalByteBloxPalette.current
    val baseSurface = surfaceColor ?: palette.surface
    val effectiveElevation by animateDpAsState(
        targetValue = if (pressed) 1.5.dp else elevation,
        animationSpec = tween(120),
        label = "neu_elev"
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.985f else 1f,
        animationSpec = tween(120),
        label = "neu_scale"
    )
    val shape = RoundedCornerShape(cornerRadius)
    val topStartTint = lerp(baseSurface, palette.neuLightShadow, if (palette.isDark) 0.16f else 0.38f)
    val bottomEndTint = lerp(baseSurface, palette.neuDarkShadow, if (palette.isDark) 0.20f else 0.14f)
    val rimColor = accentColor?.copy(alpha = if (palette.isDark) 0.42f else 0.36f)
        ?: palette.neuLightShadow.copy(alpha = if (palette.isDark) 0.26f else 0.70f)

    this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .drawBehind {
            val radiusPx = cornerRadius.toPx()
            val offsetPx = effectiveElevation.toPx()
            val blurPx = (effectiveElevation * 1.85f).toPx().coerceAtLeast(1f)
            val lightAlpha = if (palette.isDark) 0.58f else 0.88f
            val darkAlpha = if (palette.isDark) 0.78f else 0.72f

            drawIntoCanvas { canvas ->
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    val lightPaint = Paint().apply {
                        asFrameworkPaint().apply {
                            isAntiAlias = true
                            color = palette.neuLightShadow.copy(alpha = lightAlpha).toArgb()
                            maskFilter = BlurMaskFilter(blurPx, BlurMaskFilter.Blur.NORMAL)
                        }
                    }
                    canvas.drawRoundRect(
                        left = -offsetPx,
                        top = -offsetPx,
                        right = size.width - offsetPx,
                        bottom = size.height - offsetPx,
                        radiusX = radiusPx,
                        radiusY = radiusPx,
                        paint = lightPaint
                    )

                    val darkPaint = Paint().apply {
                        asFrameworkPaint().apply {
                            isAntiAlias = true
                            color = palette.neuDarkShadow.copy(alpha = darkAlpha).toArgb()
                            maskFilter = BlurMaskFilter(blurPx, BlurMaskFilter.Blur.NORMAL)
                        }
                    }
                    canvas.drawRoundRect(
                        left = offsetPx,
                        top = offsetPx,
                        right = size.width + offsetPx,
                        bottom = size.height + offsetPx,
                        radiusX = radiusPx,
                        radiusY = radiusPx,
                        paint = darkPaint
                    )
                } else {
                    // API 24-27 multi-ring soft halo fallback
                    for (step in 3 downTo 1) {
                        val factor = step / 3f
                        val spread = offsetPx * factor
                        drawRoundRect(
                            color = palette.neuLightShadow.copy(alpha = lightAlpha * 0.22f / factor),
                            topLeft = Offset(-spread, -spread),
                            size = size,
                            cornerRadius = CornerRadius(radiusPx, radiusPx)
                        )
                        drawRoundRect(
                            color = palette.neuDarkShadow.copy(alpha = darkAlpha * 0.24f / factor),
                            topLeft = Offset(spread, spread),
                            size = size,
                            cornerRadius = CornerRadius(radiusPx, radiusPx)
                        )
                    }
                }
            }
        }
        .clip(shape)
        .background(
            Brush.linearGradient(
                colors = listOf(topStartTint, baseSurface, bottomEndTint)
            )
        )
        .border(width = 1.dp, color = rimColor, shape = shape)
}

/**
 * Recessed (concave / pressed-in) Neumorphic well modifier for progress tracks,
 * segmented containers, stat wells, and inputs.
 */
fun Modifier.neumorphicInset(
    cornerRadius: Dp = 16.dp,
    insetDepth: Dp = 5.dp,
    surfaceColor: Color? = null,
    accentBorder: Color? = null
): Modifier = composed {
    val palette = LocalByteBloxPalette.current
    val baseInset = surfaceColor ?: palette.neuInsetSurface
    val shape = RoundedCornerShape(cornerRadius)

    this
        .clip(shape)
        .background(baseInset)
        .drawWithContent {
            drawContent()
            val radiusPx = cornerRadius.toPx()
            val depthPx = insetDepth.toPx()
            // Top & Left inner dark shadow
            drawRoundRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        palette.neuDarkShadow.copy(alpha = if (palette.isDark) 0.70f else 0.50f),
                        Color.Transparent
                    ),
                    start = Offset.Zero,
                    end = Offset(depthPx * 2.4f, depthPx * 2.4f)
                ),
                cornerRadius = CornerRadius(radiusPx, radiusPx),
                style = Stroke(width = depthPx)
            )
            // Bottom & Right inner highlight
            drawRoundRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.Transparent,
                        palette.neuLightShadow.copy(alpha = if (palette.isDark) 0.28f else 0.75f)
                    ),
                    start = Offset(size.width - depthPx * 2.4f, size.height - depthPx * 2.4f),
                    end = Offset(size.width, size.height)
                ),
                cornerRadius = CornerRadius(radiusPx, radiusPx),
                style = Stroke(width = depthPx * 0.8f)
            )
        }
        .then(
            if (accentBorder != null) {
                Modifier.border(1.dp, accentBorder.copy(alpha = 0.55f), shape)
            } else {
                Modifier.border(
                    0.75.dp,
                    palette.neuDarkShadow.copy(alpha = if (palette.isDark) 0.45f else 0.28f),
                    shape
                )
            }
        )
}

@Composable
fun NeumorphicSurface(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 18.dp,
    elevation: Dp = 5.dp,
    inset: Boolean = false,
    surfaceColor: Color? = null,
    accentColor: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val surfaceMod = if (inset) {
        modifier.neumorphicInset(
            cornerRadius = cornerRadius,
            surfaceColor = surfaceColor,
            accentBorder = accentColor
        )
    } else {
        modifier.neumorphicRaised(
            cornerRadius = cornerRadius,
            elevation = elevation,
            surfaceColor = surfaceColor,
            accentColor = accentColor,
            pressed = isPressed && onClick != null
        )
    }

    Box(
        modifier = surfaceMod.then(
            if (onClick != null) {
                Modifier.clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
            } else {
                Modifier
            }
        ),
        content = content
    )
}

@Composable
fun NeumorphicButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    cornerRadius: Dp = 16.dp,
    containerColor: Color? = null,
    contentColor: Color? = null,
    contentPadding: PaddingValues = PaddingValues(horizontal = 18.dp, vertical = 13.dp),
    content: @Composable RowScope.() -> Unit
) {
    val palette = LocalByteBloxPalette.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val bgColor = containerColor ?: palette.surface
    val fgColor = contentColor ?: palette.textPrimary
    val alpha = if (enabled) 1f else 0.5f

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .graphicsLayer { this.alpha = alpha }
            .neumorphicRaised(
                cornerRadius = cornerRadius,
                elevation = 5.dp,
                surfaceColor = bgColor,
                accentColor = if (containerColor != null) containerColor else palette.primary,
                pressed = isPressed && enabled
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(contentPadding)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            androidx.compose.runtime.CompositionLocalProvider(
                androidx.compose.material3.LocalContentColor provides fgColor
            ) {
                content()
            }
        }
    }
}

@Composable
fun NeumorphicProgressBar(
    progress: Float,
    fillColor: Color,
    modifier: Modifier = Modifier,
    height: Dp = 11.dp
) {
    val clamped = progress.coerceIn(0f, 1f)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .neumorphicInset(cornerRadius = height / 2, insetDepth = 3.dp)
            .padding(2.dp)
    ) {
        if (clamped > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(clamped)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(fillColor.copy(alpha = 0.85f), fillColor)
                        )
                    )
            )
        }
    }
}

/**
 * Tactile Sun / Moon Neumorphic Dark Mode toggle pill.
 */
@Composable
fun DarkModeTogglePill(
    isDark: Boolean,
    onToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = true
) {
    val palette = LocalByteBloxPalette.current
    val iconColor by animateColorAsState(
        targetValue = if (isDark) ByteBloxColors.BrightYellow else palette.primary,
        label = "theme_icon_color"
    )

    NeumorphicSurface(
        cornerRadius = 50.dp,
        elevation = 4.dp,
        accentColor = if (isDark) ByteBloxColors.BrightYellow else palette.primary,
        onClick = { onToggle(!isDark) },
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier.padding(
                horizontal = if (compact) 10.dp else 14.dp,
                vertical = if (compact) 6.dp else 8.dp
            )
        ) {
            Icon(
                imageVector = if (isDark) Icons.Rounded.DarkMode else Icons.Rounded.LightMode,
                contentDescription = if (isDark) "Dark Mode On" else "Light Mode On",
                tint = iconColor,
                modifier = Modifier.size(16.dp)
            )
            if (!compact) {
                Text(
                    text = if (isDark) "Dark" else "Light",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = palette.textPrimary,
                    fontSize = 12.sp
                )
            }
        }
    }
}
