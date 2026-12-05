package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.BatteryFull
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.preferences.AngleUnit
import com.example.data.preferences.ButtonShapeStyle
import com.example.data.preferences.DisplayGlowStyle
import com.example.data.preferences.GlowColorPreset
import com.example.data.preferences.GlowTarget
import com.example.domain.math.EvaluationResult
import com.example.domain.math.ExpressionEvaluator
import com.example.ui.CalculatorUiState
import com.example.ui.theme.OutfitFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.ThemeMode
import kotlin.math.roundToInt

private const val VIRTUAL_PHONE_WIDTH_DP = 412f
private const val VIRTUAL_PHONE_HEIGHT_DP = 872f

@Composable
fun PanelLayoutPreviewCard(
    state: CalculatorUiState,
    modifier: Modifier = Modifier
) {
    var previewFxOpen by remember { mutableStateOf(true) }
    var previewInverse by remember { mutableStateOf(false) }
    var previewAngleUnit by remember { mutableStateOf(AngleUnit.DEG) }
    var previewExpression by remember { mutableStateOf("24×4") }
    var previewHistoryExpr by remember { mutableStateOf("24 × 4") }
    var previewEvaluated by remember { mutableStateOf(false) }
    var previewResultText by remember { mutableStateOf("96") }

    val recomputePreview = remember {
        { expr: String, angle: AngleUnit ->
            if (expr.isBlank()) {
                previewResultText = ""
            } else {
                when (val res = ExpressionEvaluator.evaluate(expr, angle)) {
                    is EvaluationResult.Success -> previewResultText = res.formatted.displayText
                    is EvaluationResult.Idle -> previewResultText = expr
                    is EvaluationResult.Error -> Unit
                }
            }
        }
    }

    val appendToken = { token: String ->
        val base = if (previewEvaluated) {
            if (token.firstOrNull()?.let { it in "+−×÷^" } == true) previewResultText else ""
        } else {
            previewExpression
        }
        val next = (base + token).take(16)
        previewEvaluated = false
        previewExpression = next
        previewHistoryExpr = next
        recomputePreview(next, previewAngleUnit)
    }

    val resetSample = {
        previewEvaluated = false
        previewExpression = "24×4"
        previewHistoryExpr = "24 × 4"
        previewResultText = "96"
    }

    val onClearAll = {
        previewEvaluated = false
        previewExpression = ""
        previewHistoryExpr = ""
        previewResultText = "0"
    }

    val onBackspace = {
        if (previewEvaluated || previewExpression.length <= 1) {
            onClearAll()
        } else {
            val next = previewExpression.dropLast(1)
            previewExpression = next
            previewHistoryExpr = next
            recomputePreview(next, previewAngleUnit)
        }
    }

    val onEquals = {
        val target = previewExpression.ifBlank { previewResultText }
        when (val res = ExpressionEvaluator.evaluate(target, previewAngleUnit)) {
            is EvaluationResult.Success -> {
                previewHistoryExpr = "$target ="
                previewResultText = res.formatted.displayText
                previewExpression = res.formatted.plainText
                previewEvaluated = true
            }
            else -> Unit
        }
    }

    val glowColor = remember(state.glowColorPreset) {
        state.glowColorPreset.argb?.let { Color(it) }
    }
    val resolvedDisplayGlowColor = remember(state.displayGlowColorPreset, state.displayGlowCustomArgb) {
        when (state.displayGlowColorPreset) {
            GlowColorPreset.AUTO -> null
            GlowColorPreset.CUSTOM -> Color(state.displayGlowCustomArgb.toInt())
            else -> state.displayGlowColorPreset.argb?.let { Color(it.toInt()) }
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Header row: expressive icon badge + title + fx toggle pill
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Widgets,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(
                    text = stringResource(R.string.settings_layout_preview_label),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Surface(
                shape = CircleShape,
                color = if (previewFxOpen) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceContainerHighest
                },
                border = BorderStroke(
                    width = 1.dp,
                    color = if (previewFxOpen) {
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.42f)
                    } else {
                        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.34f)
                    }
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(CircleShape)
                    .clickable { previewFxOpen = !previewFxOpen }
                    .testTag("settings_layout_preview_toggle_fx")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Functions,
                        contentDescription = null,
                        tint = if (previewFxOpen) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = stringResource(
                            if (previewFxOpen) {
                                R.string.settings_layout_preview_fx_open
                            } else {
                                R.string.settings_layout_preview_fx_closed
                            }
                        ),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = if (previewFxOpen) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        maxLines = 1
                    )
                }
            }
        }

        // True 1:1 Smartphone Screen Replica scaled via virtual phone DPI
        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            val frameWidth = minOf(maxWidth, 274.dp)
            val screenBezel = 4.dp
            val innerWidth = (frameWidth - screenBezel * 2).coerceAtLeast(180.dp)
            val innerHeight = innerWidth * (VIRTUAL_PHONE_HEIGHT_DP / VIRTUAL_PHONE_WIDTH_DP)
            val frameHeight = innerHeight + screenBezel * 2

            Surface(
                shape = RoundedCornerShape(30.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                tonalElevation = 4.dp,
                border = BorderStroke(
                    width = 1.5.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.36f)
                ),
                modifier = Modifier
                    .width(frameWidth)
                    .height(frameHeight)
                    .testTag("settings_layout_preview_canvas")
            ) {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.background,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(screenBezel)
                        .clip(RoundedCornerShape(26.dp))
                ) {
                    val baseDensity = LocalDensity.current
                    val virtualScale = (innerWidth.value / VIRTUAL_PHONE_WIDTH_DP).coerceIn(0.45f, 0.90f)
                    val virtualPhoneDensity = remember(baseDensity, virtualScale) {
                        Density(
                            density = baseDensity.density * virtualScale,
                            fontScale = baseDensity.fontScale
                        )
                    }

                    CompositionLocalProvider(LocalDensity provides virtualPhoneDensity) {
                        VirtualPhoneCalculatorScreen(
                            state = state,
                            previewFxOpen = previewFxOpen,
                            previewInverse = previewInverse,
                            previewAngleUnit = previewAngleUnit,
                            previewExpression = previewExpression,
                            previewHistoryExpr = previewHistoryExpr,
                            previewEvaluated = previewEvaluated,
                            previewResultText = previewResultText,
                            glowColor = glowColor,
                            resolvedDisplayGlowColor = resolvedDisplayGlowColor,
                            onToggleFx = { previewFxOpen = !previewFxOpen },
                            onToggleAngleUnit = {
                                val next = if (previewAngleUnit == AngleUnit.DEG) AngleUnit.RAD else AngleUnit.DEG
                                previewAngleUnit = next
                                recomputePreview(previewExpression, next)
                            },
                            onToggleInverse = { previewInverse = !previewInverse },
                            onAppendToken = appendToken,
                            onResetSample = resetSample,
                            onClearAll = onClearAll,
                            onBackspace = onBackspace,
                            onEquals = onEquals
                        )
                    }
                }
            }
        }

        // Bottom Telemetry Pills + Hint
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PreviewMetricPill(
                label = stringResource(R.string.settings_keypad_size_title),
                value = "${(state.keypadScale * 100f).roundToInt()}%",
                modifier = Modifier.weight(1f)
            )
            PreviewMetricPill(
                label = stringResource(R.string.settings_fx_size_title),
                value = "${(state.fxScale * 100f).roundToInt()}%",
                modifier = Modifier.weight(1f)
            )
        }

        Text(
            text = stringResource(R.string.settings_layout_preview_hint),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun VirtualPhoneCalculatorScreen(
    state: CalculatorUiState,
    previewFxOpen: Boolean,
    previewInverse: Boolean,
    previewAngleUnit: AngleUnit,
    previewExpression: String,
    previewHistoryExpr: String,
    previewEvaluated: Boolean,
    previewResultText: String,
    glowColor: Color?,
    resolvedDisplayGlowColor: Color?,
    onToggleFx: () -> Unit,
    onToggleAngleUnit: () -> Unit,
    onToggleInverse: () -> Unit,
    onAppendToken: (String) -> Unit,
    onResetSample: () -> Unit,
    onClearAll: () -> Unit,
    onBackspace: () -> Unit,
    onEquals: () -> Unit
) {
    val isDarkPreview = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val kScale = state.keypadScale.coerceIn(0.80f, 1.18f)
    val fScale = state.fxScale.coerceIn(0.78f, 1.25f)
    val unifiedActive = state.fxUnifiedWithKeypad && previewFxOpen

    val keypadTextScale = (0.85f + 0.15f * kScale).coerceIn(0.84f, 1.12f)
    val fxTextScale = (0.86f + 0.14f * fScale).coerceIn(0.84f, 1.14f)

    // Real CalculatorScreen portrait metrics on a 412dp wide phone
    val baseStdRowHeight = 53.dp * kScale
    val baseStdRowGap = (8.dp * (0.85f + 0.15f * kScale)).coerceIn(4.dp, 10.dp)
    val targetStdRowHeight = if (unifiedActive) {
        (baseStdRowHeight * 0.78f).coerceIn(37.dp, 54.dp)
    } else {
        baseStdRowHeight.coerceIn(38.dp, 64.dp)
    }
    val targetStdRowGap = if (unifiedActive) {
        (baseStdRowGap * 0.82f).coerceAtLeast(5.dp)
    } else {
        baseStdRowGap
    }

    val fxTrayHeight = (106.dp * fScale).coerceIn(72.dp, 142.dp)
    val fxRowGap = (7.5.dp * (0.85f + 0.15f * fScale)).coerceIn(5.dp, 10.dp)
    val fxRowHeight = ((fxTrayHeight - fxRowGap * 2f) / 3f).coerceIn(20.dp, 44.dp)

    val stdRowHeight by animateDpAsState(
        targetValue = targetStdRowHeight,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "virtual_phone_std_row_h"
    )
    val stdRowGap by animateDpAsState(
        targetValue = targetStdRowGap,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "virtual_phone_std_row_gap"
    )
    val deckInnerPadding by animateDpAsState(
        targetValue = if (unifiedActive) 8.dp else 0.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "virtual_phone_deck_pad"
    )
    val deckOuterMargin by animateDpAsState(
        targetValue = if (unifiedActive) 10.dp else 18.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "virtual_phone_deck_margin"
    )
    val deckContainerColor by animateColorAsState(
        targetValue = if (unifiedActive) {
            MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.94f)
        } else {
            Color.Transparent
        },
        animationSpec = tween(200),
        label = "virtual_phone_deck_bg"
    )
    val deckBorderColor by animateColorAsState(
        targetValue = if (unifiedActive) {
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.28f)
        } else {
            Color.Transparent
        },
        animationSpec = tween(200),
        label = "virtual_phone_deck_border"
    )

    val standardRestingCorner = when (state.buttonShapeStyle) {
        ButtonShapeStyle.PILL -> 50.dp
        ButtonShapeStyle.SQUIRCLE -> 20.dp
        ButtonShapeStyle.SHARP -> 11.dp
    }
    val standardPressedCorner = when (state.buttonShapeStyle) {
        ButtonShapeStyle.PILL -> 14.dp
        ButtonShapeStyle.SQUIRCLE -> 11.dp
        ButtonShapeStyle.SHARP -> 6.dp
    }
    val sciRestingCorner = when (state.buttonShapeStyle) {
        ButtonShapeStyle.PILL -> 50.dp
        ButtonShapeStyle.SQUIRCLE -> 14.dp
        ButtonShapeStyle.SHARP -> 8.dp
    }
    val sciPressedCorner = when (state.buttonShapeStyle) {
        ButtonShapeStyle.PILL -> 10.dp
        ButtonShapeStyle.SQUIRCLE -> 8.dp
        ButtonShapeStyle.SHARP -> 4.dp
    }

    val chevronRotation by animateFloatAsState(
        targetValue = if (previewFxOpen) 180f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "virtual_fx_chevron"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // 1. Upper Region: CalculatorDisplay + ScientificToggleStrip (expands dynamically when fx collapses)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            val surfaceContainerColor = MaterialTheme.colorScheme.surfaceContainer
            val screenBgColor = MaterialTheme.colorScheme.background
            val rawPrimary = MaterialTheme.colorScheme.primary
            val isDarkDisplay = surfaceContainerColor.luminance() < 0.5f
            val autoGlowColor = remember(rawPrimary, isDarkDisplay) {
                val hsv = FloatArray(3)
                android.graphics.Color.colorToHSV(rawPrimary.toArgb(), hsv)
                if (isDarkDisplay && hsv[1] < 0.52f) {
                    Color(
                        android.graphics.Color.HSVToColor(
                            floatArrayOf(hsv[0], (hsv[1] + 0.26f).coerceIn(0.48f, 0.80f), hsv[2].coerceAtMost(0.92f))
                        )
                    )
                } else {
                    rawPrimary
                }
            }
            val ambientPrimary = resolvedDisplayGlowColor ?: autoGlowColor
            val displayGlowMul = state.displayGlowIntensity.coerceIn(0.40f, 2.0f)
            val themeAlphaBoost = if (isDarkDisplay) 1.0f else 1.22f

            // Top Full-Bleed CalculatorDisplay Card (32.dp rounded bottom corners)
            Surface(
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
                color = surfaceContainerColor,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .heightIn(min = 175.dp)
                    .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                    .clickable { onToggleFx() }
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (state.ambientDisplayGlow) {
                        Canvas(modifier = Modifier.matchParentSize()) {
                            val intensity = displayGlowMul * themeAlphaBoost
                            when (state.displayGlowStyle) {
                                DisplayGlowStyle.AURORA -> {
                                    val c1 = Offset(size.width * 0.22f, size.height * 0.24f)
                                    val r1 = maxOf(size.width, size.height) * 0.66f
                                    drawCircle(
                                        brush = Brush.radialGradient(
                                            0.0f to ambientPrimary.copy(alpha = (0.30f * intensity).coerceIn(0f, 0.65f)),
                                            0.44f to ambientPrimary.copy(alpha = (0.14f * intensity).coerceIn(0f, 0.34f)),
                                            0.76f to ambientPrimary.copy(alpha = (0.04f * intensity).coerceIn(0f, 0.12f)),
                                            1.0f to Color.Transparent,
                                            center = c1,
                                            radius = r1
                                        ),
                                        center = c1,
                                        radius = r1
                                    )
                                    val c2 = Offset(size.width * 0.82f, size.height * 0.50f)
                                    val r2 = maxOf(size.width, size.height) * 0.58f
                                    drawCircle(
                                        brush = Brush.radialGradient(
                                            0.0f to ambientPrimary.copy(alpha = (0.24f * intensity).coerceIn(0f, 0.54f)),
                                            0.48f to ambientPrimary.copy(alpha = (0.10f * intensity).coerceIn(0f, 0.26f)),
                                            1.0f to Color.Transparent,
                                            center = c2,
                                            radius = r2
                                        ),
                                        center = c2,
                                        radius = r2
                                    )
                                    drawRect(
                                        brush = Brush.verticalGradient(
                                            0.56f to Color.Transparent,
                                            0.78f to screenBgColor.copy(alpha = 0.44f),
                                            0.92f to screenBgColor.copy(alpha = 0.85f),
                                            1.0f to screenBgColor
                                        ),
                                        size = size
                                    )
                                }
                                DisplayGlowStyle.NEON_FRAME -> {
                                    val cornerPx = 30.dp.toPx()
                                    val softWashAlpha = (0.15f * intensity).coerceIn(0f, 0.36f)
                                    drawRect(
                                        brush = Brush.verticalGradient(
                                            0.20f to Color.Transparent,
                                            0.58f to ambientPrimary.copy(alpha = softWashAlpha),
                                            1.0f to Color.Transparent
                                        ),
                                        size = size
                                    )
                                    val strokePx = 1.8.dp.toPx()
                                    val inset = 3.5.dp.toPx()
                                    drawRoundRect(
                                        color = ambientPrimary.copy(alpha = (0.76f * intensity).coerceIn(0f, 0.95f)),
                                        topLeft = Offset(inset, -cornerPx),
                                        size = Size(
                                            size.width - inset * 2f,
                                            size.height + cornerPx - inset
                                        ),
                                        cornerRadius = CornerRadius(
                                            (cornerPx - inset).coerceAtLeast(0f),
                                            (cornerPx - inset).coerceAtLeast(0f)
                                        ),
                                        style = Stroke(width = strokePx)
                                    )
                                }
                                DisplayGlowStyle.BOTTOM_HORIZON -> {
                                    val hc = Offset(size.width * 0.48f, size.height * 0.66f)
                                    val hr = maxOf(size.width * 0.84f, size.height * 0.64f)
                                    drawCircle(
                                        brush = Brush.radialGradient(
                                            0.0f to ambientPrimary.copy(alpha = (0.38f * intensity).coerceIn(0f, 0.74f)),
                                            0.42f to ambientPrimary.copy(alpha = (0.20f * intensity).coerceIn(0f, 0.42f)),
                                            1.0f to Color.Transparent,
                                            center = hc,
                                            radius = hr
                                        ),
                                        center = hc,
                                        radius = hr
                                    )
                                    drawRect(
                                        brush = Brush.verticalGradient(
                                            0.60f to Color.Transparent,
                                            0.80f to screenBgColor.copy(alpha = 0.48f),
                                            1.0f to screenBgColor
                                        ),
                                        size = size
                                    )
                                }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 18.dp)
                    ) {
                        // Authentic Android Status Bar with punch-hole camera cutout
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp, bottom = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "12:30",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Box(
                                modifier = Modifier
                                    .size(11.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isDarkPreview) Color(0xFF0A0A0E) else Color(0xFF202227)
                                    )
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Wifi,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(14.dp)
                                )
                                Icon(
                                    imageVector = Icons.Rounded.BatteryFull,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }

                        // Symmetrical Real Display Action Bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                modifier = Modifier.height(36.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = if (state.themeMode == ThemeMode.DARK) {
                                            Icons.Rounded.DarkMode
                                        } else {
                                            Icons.Rounded.LightMode
                                        },
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(17.dp)
                                    )
                                    Text(
                                        text = stringResource(
                                            if (state.themeMode == ThemeMode.DARK) {
                                                R.string.theme_dark
                                            } else {
                                                R.string.theme_light
                                            }
                                        ),
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Medium
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                    modifier = Modifier.height(36.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.VolumeUp,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Icon(
                                            imageVector = Icons.Rounded.Vibration,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }

                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                    modifier = Modifier.height(36.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 11.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.History,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(17.dp)
                                        )
                                        Text(
                                            text = "12",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Tune,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Authentic generous vertical display space above bottom-aligned numbers
                        Spacer(modifier = Modifier.weight(1f))

                        // Secondary expression line
                        Text(
                            text = if (previewEvaluated) previewHistoryExpr else previewHistoryExpr.ifEmpty { " " },
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = OutfitFontFamily,
                                fontSize = 18.sp,
                                lineHeight = 22.sp,
                                fontFeatureSettings = "tnum",
                                platformStyle = PlatformTextStyle(includeFontPadding = false)
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.End,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp)
                        )

                        // Large display readout
                        AnimatedContent(
                            targetState = if (previewEvaluated) previewResultText else previewExpression.ifBlank { "0" },
                            transitionSpec = {
                                (fadeIn(tween(150)) + scaleIn(initialScale = 0.94f)) togetherWith
                                    (fadeOut(tween(100)) + scaleOut(targetScale = 0.97f))
                            },
                            label = "virtual_display_main",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) { mainText ->
                            Text(
                                text = mainText,
                                style = MaterialTheme.typography.displayLarge.copy(
                                    fontFamily = OutfitFontFamily,
                                    fontWeight = if (previewEvaluated) FontWeight.Medium else FontWeight.Normal,
                                    fontSize = if (mainText.length > 9) 38.sp else 52.sp,
                                    lineHeight = 56.sp,
                                    fontFeatureSettings = "tnum",
                                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                                ),
                                color = if (previewEvaluated) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                                textAlign = TextAlign.End,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        // Live preview line (matches CalculatorDisplay)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 34.dp)
                                .padding(horizontal = 8.dp),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            androidx.compose.animation.AnimatedVisibility(
                                visible = state.showLivePreview && previewResultText.isNotEmpty() && !previewEvaluated,
                                enter = fadeIn(tween(140)),
                                exit = fadeOut(tween(90))
                            ) {
                                Text(
                                    text = "= $previewResultText",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = OutfitFontFamily,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Normal,
                                        fontFeatureSettings = "tnum",
                                        platformStyle = PlatformTextStyle(includeFontPadding = false)
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.88f),
                                    textAlign = TextAlign.End,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // Display card bottom pull handle
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp, bottom = 7.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(42.dp)
                                    .height(4.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.outlineVariant)
                            )
                        }
                    }
                }
            }

            // Authentic ScientificToggleStrip (fx chip + Voice chip)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 7.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (previewFxOpen) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    },
                    modifier = Modifier
                        .height(35.dp)
                        .clip(CircleShape)
                        .clickable { onToggleFx() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Functions,
                            contentDescription = null,
                            tint = if (previewFxOpen) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.primary
                            },
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "fx",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 14.sp,
                                lineHeight = 18.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            color = if (previewFxOpen) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = null,
                            tint = if (previewFxOpen) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier
                                .size(17.dp)
                                .graphicsLayer { rotationZ = chevronRotation }
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    modifier = Modifier.height(35.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Mic,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = stringResource(R.string.voice_input_chip),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 14.sp,
                                lineHeight = 18.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }
        }

        // 2. Lower Interactive Keypad Deck (real FxScientificPanel + StandardKeypadGrid proportions)
        val modeBg = if (state.colorTintOperators || state.colorTintFx) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        }
        val modePressedBg = if (state.colorTintOperators || state.colorTintFx) {
            MaterialTheme.colorScheme.secondary
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        }
        val modeFg = if (state.colorTintOperators || state.colorTintFx) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.onSurface
        }
        val invActiveBg = if (state.colorTintUtilities || state.colorTintFx) {
            MaterialTheme.colorScheme.tertiaryContainer
        } else {
            MaterialTheme.colorScheme.primaryContainer
        }
        val invActiveFg = if (state.colorTintUtilities || state.colorTintFx) {
            MaterialTheme.colorScheme.onTertiaryContainer
        } else {
            MaterialTheme.colorScheme.onPrimaryContainer
        }
        val sciNormalBg = if (state.colorTintFx) {
            lerp(
                MaterialTheme.colorScheme.surfaceContainerHigh,
                MaterialTheme.colorScheme.primaryContainer,
                if (isDarkPreview) 0.30f else 0.36f
            )
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        }
        val sciPressedBg = if (state.colorTintFx) {
            lerp(
                MaterialTheme.colorScheme.surfaceContainerHighest,
                MaterialTheme.colorScheme.primaryContainer,
                if (isDarkPreview) 0.45f else 0.52f
            )
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        }
        val activeFuncBg = if (previewInverse) invActiveBg else sciNormalBg
        val activeFuncFg = if (previewInverse) invActiveFg else MaterialTheme.colorScheme.onSurface

        val sciLabelStyle = MaterialTheme.typography.labelLarge.copy(
            fontFamily = PlusJakartaSansFontFamily,
            fontSize = (14.5f * fxTextScale).sp,
            lineHeight = (17f * fxTextScale).sp,
            fontWeight = FontWeight.Medium,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        )
        val sciModeStyle = MaterialTheme.typography.labelMedium.copy(
            fontSize = (12.5f * fxTextScale).sp,
            lineHeight = (15f * fxTextScale).sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.3.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        )
        val operatorGlyphStyle = MaterialTheme.typography.headlineMedium.copy(
            fontSize = (30f * keypadTextScale).sp,
            lineHeight = (30f * keypadTextScale).sp,
            fontWeight = FontWeight.Medium,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        )
        val parenStyle = MaterialTheme.typography.headlineMedium.copy(
            fontFamily = PlusJakartaSansFontFamily,
            fontSize = (22f * keypadTextScale).sp,
            fontWeight = FontWeight.Normal
        )

        CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = deckContainerColor,
                border = BorderStroke(1.dp, deckBorderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = deckOuterMargin)
                    .padding(top = 2.dp, bottom = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(deckInnerPadding)
                ) {
                    // Full 5x3 Scientific Panel
                    AnimatedVisibility(
                        visible = previewFxOpen,
                        enter = fadeIn(tween(180)) + expandVertically(
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioNoBouncy,
                                stiffness = Spring.StiffnessMediumLow
                            )
                        ),
                        exit = fadeOut(tween(130)) + shrinkVertically()
                    ) {
                        val fxAccentGlow = state.glowTarget != GlowTarget.OFF
                        val fxAllGlow = state.glowTarget == GlowTarget.ALL_KEYS
                        val fxInvGlow = state.glowTarget == GlowTarget.ALL_KEYS ||
                            (state.glowTarget == GlowTarget.ACCENT_KEYS && previewInverse)

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = if (unifiedActive) 7.dp else 10.dp),
                            verticalArrangement = Arrangement.spacedBy(fxRowGap)
                        ) {
                            // Row 1: DEG/RAD, INV, sin, cos, tan
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(fxRowGap)
                            ) {
                                ScientificCalcButton(
                                    label = previewAngleUnit.name,
                                    isActive = true,
                                    testTag = "preview_fx_angle",
                                    onClick = onToggleAngleUnit,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciModeStyle,
                                    containerColor = modeBg,
                                    pressedContainerColor = modePressedBg,
                                    contentColorOverride = modeFg,
                                    hasGlow = fxAccentGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = "INV",
                                    isActive = previewInverse,
                                    testTag = "preview_fx_inv",
                                    onClick = onToggleInverse,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciModeStyle,
                                    containerColor = if (previewInverse) invActiveBg else sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = if (previewInverse) invActiveFg else MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxInvGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                listOf(
                                    (if (previewInverse) "sin⁻¹" else "sin") to (if (previewInverse) "sin⁻¹(" else "sin("),
                                    (if (previewInverse) "cos⁻¹" else "cos") to (if (previewInverse) "cos⁻¹(" else "cos("),
                                    (if (previewInverse) "tan⁻¹" else "tan") to (if (previewInverse) "tan⁻¹(" else "tan(")
                                ).forEachIndexed { idx, (lbl, token) ->
                                    ScientificCalcButton(
                                        label = lbl,
                                        isActive = previewInverse,
                                        testTag = "preview_fx_r1_$idx",
                                        onClick = { onAppendToken(token) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(fxRowHeight),
                                        restingCornerRadius = sciRestingCorner,
                                        pressedCornerRadius = sciPressedCorner,
                                        textStyle = sciLabelStyle,
                                        containerColor = activeFuncBg,
                                        pressedContainerColor = sciPressedBg,
                                        contentColorOverride = activeFuncFg,
                                        hasGlow = fxInvGlow,
                                        glowIntensity = state.glowIntensity,
                                        keyPressEffect = state.keyPressEffect,
                                        pressSparksEnabled = state.pressSparksEnabled,
                                        expressiveTouchStyle = state.expressiveTouchStyle
                                    )
                                }
                            }

                            // Row 2: π, e, xʸ, ln, log
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(fxRowGap)
                            ) {
                                ScientificCalcButton(
                                    label = "π",
                                    isActive = false,
                                    testTag = "preview_fx_pi",
                                    onClick = { onAppendToken("π") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxAllGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = "e",
                                    isActive = false,
                                    testTag = "preview_fx_e",
                                    onClick = { onAppendToken("e") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxAllGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = "xʸ",
                                    isActive = false,
                                    testTag = "preview_fx_pow",
                                    onClick = { onAppendToken("^") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxAllGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = if (previewInverse) "eˣ" else "ln",
                                    isActive = previewInverse,
                                    testTag = "preview_fx_ln",
                                    onClick = { onAppendToken(if (previewInverse) "e^" else "ln(") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = activeFuncBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = activeFuncFg,
                                    hasGlow = fxInvGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = if (previewInverse) "10ˣ" else "log",
                                    isActive = previewInverse,
                                    testTag = "preview_fx_log",
                                    onClick = { onAppendToken(if (previewInverse) "10^" else "log(") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = activeFuncBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = activeFuncFg,
                                    hasGlow = fxInvGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                            }

                            // Row 3: (, ), √, x!, ±
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(fxRowGap)
                            ) {
                                ScientificCalcButton(
                                    label = "(",
                                    isActive = false,
                                    testTag = "preview_fx_lparen",
                                    onClick = { onAppendToken("(") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxAllGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = ")",
                                    isActive = false,
                                    testTag = "preview_fx_rparen",
                                    onClick = { onAppendToken(")") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxAllGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = if (previewInverse) "x²" else "√",
                                    isActive = previewInverse,
                                    testTag = "preview_fx_sqrt",
                                    onClick = { onAppendToken(if (previewInverse) "^2" else "√(") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = activeFuncBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = activeFuncFg,
                                    hasGlow = fxInvGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = "x!",
                                    isActive = false,
                                    testTag = "preview_fx_fact",
                                    onClick = { onAppendToken("!") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxAllGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                                ScientificCalcButton(
                                    label = "±",
                                    isActive = false,
                                    testTag = "preview_fx_sign",
                                    onClick = onResetSample,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(fxRowHeight),
                                    restingCornerRadius = sciRestingCorner,
                                    pressedCornerRadius = sciPressedCorner,
                                    textStyle = sciLabelStyle,
                                    containerColor = sciNormalBg,
                                    pressedContainerColor = sciPressedBg,
                                    contentColorOverride = MaterialTheme.colorScheme.onSurface,
                                    hasGlow = fxAllGlow,
                                    glowIntensity = state.glowIntensity,
                                    keyPressEffect = state.keyPressEffect,
                                    pressSparksEnabled = state.pressSparksEnabled,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                            }
                        }
                    }

                    AnimatedVisibility(
                        visible = unifiedActive,
                        enter = fadeIn(tween(180)),
                        exit = fadeOut(tween(120))
                    ) {
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.26f),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                        )
                    }

                    // Full 4x5 Standard Keypad Grid
                    val keyGlow = state.glowTarget == GlowTarget.ALL_KEYS
                    val accentGlow = state.glowTarget != GlowTarget.OFF
                    val stdColGap = 10.dp

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = if (unifiedActive) 4.dp else 0.dp),
                        verticalArrangement = Arrangement.spacedBy(stdRowGap)
                    ) {
                        // Row 1: AC, ( ), %, ÷
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(stdColGap)
                        ) {
                            ExpressiveCalcButton(
                                label = "AC",
                                role = CalcButtonRole.UTILITY,
                                testTag = "preview_key_ac",
                                onClick = {
                                    if (previewExpression.isEmpty()) onResetSample() else onClearAll()
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = accentGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = state.colorTintUtilities,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                textScale = keypadTextScale
                            )
                            ExpressiveCalcButton(
                                label = "( )",
                                role = CalcButtonRole.OPERATOR,
                                testTag = "preview_key_paren",
                                onClick = {
                                    val opens = previewExpression.count { it == '(' }
                                    val closes = previewExpression.count { it == ')' }
                                    onAppendToken(if (opens > closes) ")" else "(")
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = keyGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = state.colorTintOperators,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                textScale = keypadTextScale
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = "(", style = parenStyle)
                                    Text(text = ")", style = parenStyle)
                                }
                            }
                            ExpressiveCalcButton(
                                label = "%",
                                role = CalcButtonRole.OPERATOR,
                                testTag = "preview_key_percent",
                                onClick = { onAppendToken("%") },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = keyGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = state.colorTintOperators,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                textScale = keypadTextScale
                            )
                            ExpressiveCalcButton(
                                label = "÷",
                                role = CalcButtonRole.OPERATOR,
                                testTag = "preview_key_div",
                                onClick = { onAppendToken("÷") },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = keyGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = state.colorTintOperators,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                textStyle = operatorGlyphStyle
                            )
                        }

                        // Row 2: 7, 8, 9, ×
                        VirtualPhoneDigitRow(
                            digits = listOf("7", "8", "9"),
                            operatorLabel = "×",
                            operatorTestTag = "preview_key_mul",
                            onDigitClick = onAppendToken,
                            onOperatorClick = { onAppendToken("×") },
                            rowHeight = stdRowHeight,
                            colGap = stdColGap,
                            state = state,
                            glowColor = glowColor,
                            restingCorner = standardRestingCorner,
                            pressedCorner = standardPressedCorner,
                            keypadTextScale = keypadTextScale,
                            operatorGlyphStyle = operatorGlyphStyle
                        )

                        // Row 3: 4, 5, 6, −
                        VirtualPhoneDigitRow(
                            digits = listOf("4", "5", "6"),
                            operatorLabel = "−",
                            operatorTestTag = "preview_key_sub",
                            onDigitClick = onAppendToken,
                            onOperatorClick = { onAppendToken("−") },
                            rowHeight = stdRowHeight,
                            colGap = stdColGap,
                            state = state,
                            glowColor = glowColor,
                            restingCorner = standardRestingCorner,
                            pressedCorner = standardPressedCorner,
                            keypadTextScale = keypadTextScale,
                            operatorGlyphStyle = operatorGlyphStyle
                        )

                        // Row 4: 1, 2, 3, +
                        VirtualPhoneDigitRow(
                            digits = listOf("1", "2", "3"),
                            operatorLabel = "+",
                            operatorTestTag = "preview_key_add",
                            onDigitClick = onAppendToken,
                            onOperatorClick = { onAppendToken("+") },
                            rowHeight = stdRowHeight,
                            colGap = stdColGap,
                            state = state,
                            glowColor = glowColor,
                            restingCorner = standardRestingCorner,
                            pressedCorner = standardPressedCorner,
                            keypadTextScale = keypadTextScale,
                            operatorGlyphStyle = operatorGlyphStyle
                        )

                        // Row 5: 0, ., ⌫, =
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(stdColGap)
                        ) {
                            ExpressiveCalcButton(
                                label = "0",
                                role = CalcButtonRole.DIGIT,
                                testTag = "preview_key_0",
                                onClick = { onAppendToken("0") },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = keyGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = state.colorTintDigits,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                textScale = keypadTextScale
                            )
                            ExpressiveCalcButton(
                                label = ".",
                                role = CalcButtonRole.DIGIT,
                                testTag = "preview_key_dot",
                                onClick = { onAppendToken(".") },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = keyGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = state.colorTintDigits,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                textScale = keypadTextScale
                            )
                            ExpressiveCalcButton(
                                label = "⌫",
                                role = CalcButtonRole.UTILITY,
                                testTag = "preview_key_backspace",
                                onClick = onBackspace,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = accentGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = state.colorTintUtilities,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                contentDescriptionText = stringResource(R.string.cd_backspace)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.Backspace,
                                    contentDescription = stringResource(R.string.cd_backspace),
                                    modifier = Modifier.size((24f * keypadTextScale).dp)
                                )
                            }
                            ExpressiveCalcButton(
                                label = "=",
                                role = CalcButtonRole.EQUALS,
                                testTag = "preview_key_eq",
                                onClick = onEquals,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(stdRowHeight),
                                hasGlow = accentGlow,
                                glowIntensity = state.glowIntensity,
                                glowColorOverride = glowColor,
                                colorTintEnabled = true,
                                keyPressEffect = state.keyPressEffect,
                                pressSparksEnabled = state.pressSparksEnabled,
                                expressiveTouchStyle = state.expressiveTouchStyle,
                                glowBreathingEnabled = state.glowBreathingEnabled,
                                restingCornerRadius = standardRestingCorner,
                                pressedCornerRadius = standardPressedCorner,
                                textStyle = operatorGlyphStyle
                            )
                        }
                    }
                }
            }
        }

        // 3. Realistic Android Edge-to-Edge Gesture Navigation Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .width(108.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.28f))
            )
        }
    }
}

@Composable
private fun VirtualPhoneDigitRow(
    digits: List<String>,
    operatorLabel: String,
    operatorTestTag: String,
    onDigitClick: (String) -> Unit,
    onOperatorClick: () -> Unit,
    rowHeight: Dp,
    colGap: Dp,
    state: CalculatorUiState,
    glowColor: Color?,
    restingCorner: Dp,
    pressedCorner: Dp,
    keypadTextScale: Float,
    operatorGlyphStyle: androidx.compose.ui.text.TextStyle
) {
    val keyGlow = state.glowTarget == GlowTarget.ALL_KEYS
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(colGap)
    ) {
        digits.forEach { digit ->
            ExpressiveCalcButton(
                label = digit,
                role = CalcButtonRole.DIGIT,
                testTag = "preview_key_$digit",
                onClick = { onDigitClick(digit) },
                modifier = Modifier
                    .weight(1f)
                    .height(rowHeight),
                hasGlow = keyGlow,
                glowIntensity = state.glowIntensity,
                glowColorOverride = glowColor,
                colorTintEnabled = state.colorTintDigits,
                keyPressEffect = state.keyPressEffect,
                pressSparksEnabled = state.pressSparksEnabled,
                expressiveTouchStyle = state.expressiveTouchStyle,
                glowBreathingEnabled = state.glowBreathingEnabled,
                restingCornerRadius = restingCorner,
                pressedCornerRadius = pressedCorner,
                textScale = keypadTextScale
            )
        }
        ExpressiveCalcButton(
            label = operatorLabel,
            role = CalcButtonRole.OPERATOR,
            testTag = operatorTestTag,
            onClick = onOperatorClick,
            modifier = Modifier
                .weight(1f)
                .height(rowHeight),
            hasGlow = keyGlow,
            glowIntensity = state.glowIntensity,
            glowColorOverride = glowColor,
            colorTintEnabled = state.colorTintOperators,
            keyPressEffect = state.keyPressEffect,
            pressSparksEnabled = state.pressSparksEnabled,
            expressiveTouchStyle = state.expressiveTouchStyle,
            glowBreathingEnabled = state.glowBreathingEnabled,
            restingCornerRadius = restingCorner,
            pressedCornerRadius = pressedCorner,
            textStyle = operatorGlyphStyle
        )
    }
}

@Composable
private fun PreviewMetricPill(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
