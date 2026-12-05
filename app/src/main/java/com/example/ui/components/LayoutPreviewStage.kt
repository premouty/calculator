package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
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
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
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
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.preferences.AngleUnit
import com.example.data.preferences.ButtonShapeStyle
import com.example.data.preferences.DisplayGlowStyle
import com.example.data.preferences.ExpressiveTouchStyle
import com.example.data.preferences.GlowColorPreset
import com.example.data.preferences.GlowTarget
import com.example.data.preferences.KeyPressEffect
import com.example.domain.math.EvaluationResult
import com.example.domain.math.ExpressionEvaluator
import com.example.ui.CalculatorUiState
import com.example.ui.theme.OutfitFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.ThemeMode
import kotlin.math.roundToInt

private const val VIRTUAL_PHONE_WIDTH_DP = 412f
private const val VIRTUAL_PHONE_HEIGHT_DP = 872f

@Immutable
data class LayoutPreviewState(
    val themeMode: ThemeMode,
    val buttonShapeStyle: ButtonShapeStyle,
    val colorTintOperators: Boolean,
    val colorTintUtilities: Boolean,
    val colorTintDigits: Boolean,
    val colorTintFx: Boolean,
    val showLivePreview: Boolean,
    val ambientDisplayGlow: Boolean,
    val keypadScale: Float,
    val fxScale: Float,
    val fxUnifiedWithKeypad: Boolean,
    val glowTarget: GlowTarget,
    val glowIntensity: Float,
    val glowColorPreset: GlowColorPreset,
    val keyPressEffect: KeyPressEffect,
    val pressSparksEnabled: Boolean,
    val expressiveTouchStyle: ExpressiveTouchStyle,
    val glowBreathingEnabled: Boolean,
    val displayGlowStyle: DisplayGlowStyle,
    val displayGlowIntensity: Float,
    val displayGlowColorPreset: GlowColorPreset,
    val displayGlowCustomArgb: Long
)

fun CalculatorUiState.toLayoutPreviewState(): LayoutPreviewState = LayoutPreviewState(
    themeMode = themeMode,
    buttonShapeStyle = buttonShapeStyle,
    colorTintOperators = colorTintOperators,
    colorTintUtilities = colorTintUtilities,
    colorTintDigits = colorTintDigits,
    colorTintFx = colorTintFx,
    showLivePreview = showLivePreview,
    ambientDisplayGlow = ambientDisplayGlow,
    keypadScale = keypadScale,
    fxScale = fxScale,
    fxUnifiedWithKeypad = fxUnifiedWithKeypad,
    glowTarget = glowTarget,
    glowIntensity = glowIntensity,
    glowColorPreset = glowColorPreset,
    keyPressEffect = keyPressEffect,
    pressSparksEnabled = pressSparksEnabled,
    expressiveTouchStyle = expressiveTouchStyle,
    glowBreathingEnabled = glowBreathingEnabled,
    displayGlowStyle = displayGlowStyle,
    displayGlowIntensity = displayGlowIntensity,
    displayGlowColorPreset = displayGlowColorPreset,
    displayGlowCustomArgb = displayGlowCustomArgb
)

@Composable
fun PanelLayoutPreviewCard(
    state: CalculatorUiState,
    modifier: Modifier = Modifier
) {
    val previewState = remember(
        state.themeMode,
        state.buttonShapeStyle,
        state.colorTintOperators,
        state.colorTintUtilities,
        state.colorTintDigits,
        state.colorTintFx,
        state.showLivePreview,
        state.ambientDisplayGlow,
        state.keypadScale,
        state.fxScale,
        state.fxUnifiedWithKeypad,
        state.glowTarget,
        state.glowIntensity,
        state.glowColorPreset,
        state.keyPressEffect,
        state.pressSparksEnabled,
        state.expressiveTouchStyle,
        state.glowBreathingEnabled,
        state.displayGlowStyle,
        state.displayGlowIntensity,
        state.displayGlowColorPreset,
        state.displayGlowCustomArgb
    ) {
        state.toLayoutPreviewState()
    }
    PanelLayoutPreviewCard(state = previewState, modifier = modifier)
}

@Composable
fun PanelLayoutPreviewCard(
    state: LayoutPreviewState,
    modifier: Modifier = Modifier
) {
    var previewFxOpen by remember { mutableStateOf(true) }
    var previewInverse by remember { mutableStateOf(false) }
    var previewAngleUnit by remember { mutableStateOf(AngleUnit.DEG) }
    var previewExpression by remember { mutableStateOf("24×4") }
    var previewHistoryExpr by remember { mutableStateOf("24 × 4") }
    var previewEvaluated by remember { mutableStateOf(false) }
    var previewResultText by remember { mutableStateOf("96") }

    val currentPreviewExpression by rememberUpdatedState(previewExpression)
    val currentPreviewResultText by rememberUpdatedState(previewResultText)
    val currentPreviewEvaluated by rememberUpdatedState(previewEvaluated)
    val currentPreviewAngleUnit by rememberUpdatedState(previewAngleUnit)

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

    val appendToken = remember {
        { token: String ->
            val base = if (currentPreviewEvaluated) {
                if (token.firstOrNull()?.let { it in "+−×÷^" } == true) currentPreviewResultText else ""
            } else {
                currentPreviewExpression
            }
            val next = (base + token).take(16)
            previewEvaluated = false
            previewExpression = next
            previewHistoryExpr = next
            recomputePreview(next, currentPreviewAngleUnit)
        }
    }

    val resetSample = remember {
        {
            previewEvaluated = false
            previewExpression = "24×4"
            previewHistoryExpr = "24 × 4"
            previewResultText = "96"
        }
    }

    val onClearAll = remember {
        {
            previewEvaluated = false
            previewExpression = ""
            previewHistoryExpr = ""
            previewResultText = "0"
        }
    }

    val onAcOrReset = remember {
        {
            if (currentPreviewExpression.isEmpty()) resetSample() else onClearAll()
        }
    }

    val onSmartParen = remember {
        {
            val expr = currentPreviewExpression
            val opens = expr.count { it == '(' }
            val closes = expr.count { it == ')' }
            appendToken(if (opens > closes) ")" else "(")
        }
    }

    val onBackspace = remember {
        {
            val expr = currentPreviewExpression
            if (currentPreviewEvaluated || expr.length <= 1) {
                onClearAll()
            } else {
                val next = expr.dropLast(1)
                previewExpression = next
                previewHistoryExpr = next
                recomputePreview(next, currentPreviewAngleUnit)
            }
        }
    }

    val onEquals = remember {
        {
            val target = currentPreviewExpression.ifBlank { currentPreviewResultText }
            when (val res = ExpressionEvaluator.evaluate(target, currentPreviewAngleUnit)) {
                is EvaluationResult.Success -> {
                    previewHistoryExpr = "$target ="
                    previewResultText = res.formatted.displayText
                    previewExpression = res.formatted.plainText
                    previewEvaluated = true
                }
                else -> Unit
            }
        }
    }

    val onToggleFx = remember { { previewFxOpen = !previewFxOpen } }
    val onToggleInverse = remember { { previewInverse = !previewInverse } }
    val onToggleAngleUnit = remember {
        {
            val next = if (currentPreviewAngleUnit == AngleUnit.DEG) AngleUnit.RAD else AngleUnit.DEG
            previewAngleUnit = next
            recomputePreview(currentPreviewExpression, next)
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
                    .clickable(onClick = onToggleFx)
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
                            onToggleFx = onToggleFx,
                            onToggleAngleUnit = onToggleAngleUnit,
                            onToggleInverse = onToggleInverse,
                            onAppendToken = appendToken,
                            onResetSample = resetSample,
                            onAcOrReset = onAcOrReset,
                            onSmartParen = onSmartParen,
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
    state: LayoutPreviewState,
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
    onAcOrReset: () -> Unit,
    onSmartParen: () -> Unit,
    onBackspace: () -> Unit,
    onEquals: () -> Unit
) {
    val backgroundColor = MaterialTheme.colorScheme.background
    val isDarkPreview = remember(backgroundColor) { backgroundColor.luminance() < 0.5f }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        // 1. Upper Region: CalculatorDisplay + ScientificToggleStrip (expands dynamically when fx collapses)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            VirtualPhoneDisplayCard(
                themeMode = state.themeMode,
                showLivePreview = state.showLivePreview,
                ambientDisplayGlow = state.ambientDisplayGlow,
                displayGlowStyle = state.displayGlowStyle,
                displayGlowIntensity = state.displayGlowIntensity,
                resolvedDisplayGlowColor = resolvedDisplayGlowColor,
                isDarkPreview = isDarkPreview,
                previewExpression = previewExpression,
                previewHistoryExpr = previewHistoryExpr,
                previewEvaluated = previewEvaluated,
                previewResultText = previewResultText,
                onToggleFx = onToggleFx,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .heightIn(min = 175.dp)
            )

            VirtualPhoneToggleStrip(
                previewFxOpen = previewFxOpen,
                onToggleFx = onToggleFx
            )
        }

        // 2. Lower Interactive Keypad Deck (single-pass Layout grids, isolated from display text updates)
        VirtualPhoneKeypadDeck(
            state = state,
            isDarkPreview = isDarkPreview,
            previewFxOpen = previewFxOpen,
            previewInverse = previewInverse,
            previewAngleUnit = previewAngleUnit,
            glowColor = glowColor,
            onToggleAngleUnit = onToggleAngleUnit,
            onToggleInverse = onToggleInverse,
            onAppendToken = onAppendToken,
            onResetSample = onResetSample,
            onAcOrReset = onAcOrReset,
            onSmartParen = onSmartParen,
            onBackspace = onBackspace,
            onEquals = onEquals
        )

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
private fun VirtualPhoneDisplayCard(
    themeMode: ThemeMode,
    showLivePreview: Boolean,
    ambientDisplayGlow: Boolean,
    displayGlowStyle: DisplayGlowStyle,
    displayGlowIntensity: Float,
    resolvedDisplayGlowColor: Color?,
    isDarkPreview: Boolean,
    previewExpression: String,
    previewHistoryExpr: String,
    previewEvaluated: Boolean,
    previewResultText: String,
    onToggleFx: () -> Unit,
    modifier: Modifier = Modifier
) {
    val surfaceContainerColor = MaterialTheme.colorScheme.surfaceContainer
    val screenBgColor = MaterialTheme.colorScheme.background
    val rawPrimary = MaterialTheme.colorScheme.primary
    val isDarkDisplay = remember(surfaceContainerColor) { surfaceContainerColor.luminance() < 0.5f }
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
    val displayGlowMul = displayGlowIntensity.coerceIn(0.40f, 2.0f)
    val themeAlphaBoost = if (isDarkDisplay) 1.0f else 1.22f
    val displayShape = remember { RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp) }

    Surface(
        shape = displayShape,
        color = surfaceContainerColor,
        modifier = modifier
            .clip(displayShape)
            .clickable(onClick = onToggleFx)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (ambientDisplayGlow) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .drawWithCache {
                            val intensity = displayGlowMul * themeAlphaBoost
                            when (displayGlowStyle) {
                                DisplayGlowStyle.AURORA -> {
                                    val c1 = Offset(size.width * 0.22f, size.height * 0.24f)
                                    val r1 = maxOf(size.width, size.height) * 0.66f
                                    val b1 = Brush.radialGradient(
                                        0.0f to ambientPrimary.copy(alpha = (0.30f * intensity).coerceIn(0f, 0.65f)),
                                        0.44f to ambientPrimary.copy(alpha = (0.14f * intensity).coerceIn(0f, 0.34f)),
                                        0.76f to ambientPrimary.copy(alpha = (0.04f * intensity).coerceIn(0f, 0.12f)),
                                        1.0f to Color.Transparent,
                                        center = c1,
                                        radius = r1
                                    )
                                    val c2 = Offset(size.width * 0.82f, size.height * 0.50f)
                                    val r2 = maxOf(size.width, size.height) * 0.58f
                                    val b2 = Brush.radialGradient(
                                        0.0f to ambientPrimary.copy(alpha = (0.24f * intensity).coerceIn(0f, 0.54f)),
                                        0.48f to ambientPrimary.copy(alpha = (0.10f * intensity).coerceIn(0f, 0.26f)),
                                        1.0f to Color.Transparent,
                                        center = c2,
                                        radius = r2
                                    )
                                    val dissolve = Brush.verticalGradient(
                                        0.56f to Color.Transparent,
                                        0.78f to screenBgColor.copy(alpha = 0.44f),
                                        0.92f to screenBgColor.copy(alpha = 0.85f),
                                        1.0f to screenBgColor
                                    )
                                    onDrawBehind {
                                        drawCircle(brush = b1, center = c1, radius = r1)
                                        drawCircle(brush = b2, center = c2, radius = r2)
                                        drawRect(brush = dissolve, size = size)
                                    }
                                }
                                DisplayGlowStyle.NEON_FRAME -> {
                                    val cornerPx = 30.dp.toPx()
                                    val softWashAlpha = (0.15f * intensity).coerceIn(0f, 0.36f)
                                    val wash = Brush.verticalGradient(
                                        0.20f to Color.Transparent,
                                        0.58f to ambientPrimary.copy(alpha = softWashAlpha),
                                        1.0f to Color.Transparent
                                    )
                                    val strokePx = 1.8.dp.toPx()
                                    val inset = 3.5.dp.toPx()
                                    val strokeColor = ambientPrimary.copy(alpha = (0.76f * intensity).coerceIn(0f, 0.95f))
                                    val cornerRadius = CornerRadius(
                                        (cornerPx - inset).coerceAtLeast(0f),
                                        (cornerPx - inset).coerceAtLeast(0f)
                                    )
                                    val strokeStyle = Stroke(width = strokePx)
                                    val rectTopLeft = Offset(inset, -cornerPx)
                                    val rectSize = Size(
                                        size.width - inset * 2f,
                                        size.height + cornerPx - inset
                                    )
                                    onDrawBehind {
                                        drawRect(brush = wash, size = size)
                                        drawRoundRect(
                                            color = strokeColor,
                                            topLeft = rectTopLeft,
                                            size = rectSize,
                                            cornerRadius = cornerRadius,
                                            style = strokeStyle
                                        )
                                    }
                                }
                                DisplayGlowStyle.BOTTOM_HORIZON -> {
                                    val hc = Offset(size.width * 0.48f, size.height * 0.66f)
                                    val hr = maxOf(size.width * 0.84f, size.height * 0.64f)
                                    val radial = Brush.radialGradient(
                                        0.0f to ambientPrimary.copy(alpha = (0.38f * intensity).coerceIn(0f, 0.74f)),
                                        0.42f to ambientPrimary.copy(alpha = (0.20f * intensity).coerceIn(0f, 0.42f)),
                                        1.0f to Color.Transparent,
                                        center = hc,
                                        radius = hr
                                    )
                                    val dissolve = Brush.verticalGradient(
                                        0.60f to Color.Transparent,
                                        0.80f to screenBgColor.copy(alpha = 0.48f),
                                        1.0f to screenBgColor
                                    )
                                    onDrawBehind {
                                        drawCircle(brush = radial, center = hc, radius = hr)
                                        drawRect(brush = dissolve, size = size)
                                    }
                                }
                            }
                        }
                )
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
                                imageVector = if (themeMode == ThemeMode.DARK) {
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
                                    if (themeMode == ThemeMode.DARK) {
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
                        visible = showLivePreview && previewResultText.isNotEmpty() && !previewEvaluated,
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
}

@Composable
private fun VirtualPhoneToggleStrip(
    previewFxOpen: Boolean,
    onToggleFx: () -> Unit
) {
    val chevronRotationState = animateFloatAsState(
        targetValue = if (previewFxOpen) 180f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "virtual_fx_chevron"
    )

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
                .clickable(onClick = onToggleFx)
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
                        .graphicsLayer { rotationZ = chevronRotationState.value }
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

@Composable
private fun VirtualPhoneKeypadDeck(
    state: LayoutPreviewState,
    isDarkPreview: Boolean,
    previewFxOpen: Boolean,
    previewInverse: Boolean,
    previewAngleUnit: AngleUnit,
    glowColor: Color?,
    onToggleAngleUnit: () -> Unit,
    onToggleInverse: () -> Unit,
    onAppendToken: (String) -> Unit,
    onResetSample: () -> Unit,
    onAcOrReset: () -> Unit,
    onSmartParen: () -> Unit,
    onBackspace: () -> Unit,
    onEquals: () -> Unit
) {
    val kScale = state.keypadScale.coerceIn(0.80f, 1.18f)
    val fScale = state.fxScale.coerceIn(0.78f, 1.25f)
    val unifiedActive = state.fxUnifiedWithKeypad && previewFxOpen

    val keypadTextScale = (0.85f + 0.15f * kScale).coerceIn(0.84f, 1.12f)
    val fxTextScale = (0.86f + 0.14f * fScale).coerceIn(0.84f, 1.14f)

    // Real CalculatorScreen portrait metrics on a 412dp wide phone
    val baseStdRowHeight = 53.dp * kScale
    val baseStdRowGap = (8.dp * (0.85f + 0.15f * kScale)).coerceIn(4.dp, 10.dp)
    val collapsedStdRowHeight = baseStdRowHeight.coerceIn(38.dp, 64.dp)
    val expandedStdRowHeight = (baseStdRowHeight * 0.78f).coerceIn(37.dp, 54.dp)
    val collapsedStdRowGap = baseStdRowGap
    val expandedStdRowGap = (baseStdRowGap * 0.82f).coerceAtLeast(5.dp)

    val fxTrayHeight = (106.dp * fScale).coerceIn(72.dp, 142.dp)
    val fxRowGap = (7.5.dp * (0.85f + 0.15f * fScale)).coerceIn(5.dp, 10.dp)
    val fxRowHeight = ((fxTrayHeight - fxRowGap * 2f) / 3f).coerceIn(20.dp, 44.dp)

    // Single animated float drives unified deck padding/margin/surface/compression with 0 recompositions
    val unifiedBlendState = animateFloatAsState(
        targetValue = if (unifiedActive) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "virtual_phone_unified_blend"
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

    val colorScheme = MaterialTheme.colorScheme
    val modeBg = if (state.colorTintOperators || state.colorTintFx) {
        colorScheme.secondaryContainer
    } else {
        colorScheme.surfaceContainerHighest
    }
    val modePressedBg = if (state.colorTintOperators || state.colorTintFx) {
        colorScheme.secondary
    } else {
        colorScheme.surfaceContainerHigh
    }
    val modeFg = if (state.colorTintOperators || state.colorTintFx) {
        colorScheme.onSecondaryContainer
    } else {
        colorScheme.onSurface
    }
    val invActiveBg = if (state.colorTintUtilities || state.colorTintFx) {
        colorScheme.tertiaryContainer
    } else {
        colorScheme.primaryContainer
    }
    val invActiveFg = if (state.colorTintUtilities || state.colorTintFx) {
        colorScheme.onTertiaryContainer
    } else {
        colorScheme.onPrimaryContainer
    }
    val sciNormalBg = remember(state.colorTintFx, isDarkPreview, colorScheme) {
        if (state.colorTintFx) {
            lerp(
                colorScheme.surfaceContainerHigh,
                colorScheme.primaryContainer,
                if (isDarkPreview) 0.30f else 0.36f
            )
        } else {
            colorScheme.surfaceContainerHigh
        }
    }
    val sciPressedBg = remember(state.colorTintFx, isDarkPreview, colorScheme) {
        if (state.colorTintFx) {
            lerp(
                colorScheme.surfaceContainerHighest,
                colorScheme.primaryContainer,
                if (isDarkPreview) 0.45f else 0.52f
            )
        } else {
            colorScheme.surfaceContainerHighest
        }
    }
    val activeFuncBg = if (previewInverse) invActiveBg else sciNormalBg
    val activeFuncFg = if (previewInverse) invActiveFg else colorScheme.onSurface

    val typography = MaterialTheme.typography
    val sciLabelStyle = remember(fxTextScale, typography) {
        typography.labelLarge.copy(
            fontFamily = PlusJakartaSansFontFamily,
            fontSize = (14.5f * fxTextScale).sp,
            lineHeight = (17f * fxTextScale).sp,
            fontWeight = FontWeight.Medium,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        )
    }
    val sciModeStyle = remember(fxTextScale, typography) {
        typography.labelMedium.copy(
            fontSize = (12.5f * fxTextScale).sp,
            lineHeight = (15f * fxTextScale).sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.3.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        )
    }
    val operatorGlyphStyle = remember(keypadTextScale, typography) {
        typography.headlineMedium.copy(
            fontSize = (30f * keypadTextScale).sp,
            lineHeight = (30f * keypadTextScale).sp,
            fontWeight = FontWeight.Medium,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        )
    }
    val parenStyle = remember(keypadTextScale, typography) {
        typography.headlineMedium.copy(
            fontFamily = PlusJakartaSansFontFamily,
            fontSize = (22f * keypadTextScale).sp,
            fontWeight = FontWeight.Normal
        )
    }

    val deckSurfaceTarget = colorScheme.surfaceContainerLow
    val deckBorderTarget = colorScheme.outlineVariant

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .layout { measurable, constraints ->
                    val b = unifiedBlendState.value.coerceIn(0f, 1f)
                    val outerMarginPx = ((18f - 8f * b).dp).roundToPx().coerceAtLeast(0)
                    val topPadPx = 2.dp.roundToPx()
                    val bottomPadPx = 6.dp.roundToPx()
                    val innerPadPx = (8f * b).dp.roundToPx().coerceAtLeast(0)
                    val totalHorizInset = (outerMarginPx + innerPadPx) * 2
                    val childMaxW = (constraints.maxWidth - totalHorizInset).coerceAtLeast(0)
                    val childMinW = (constraints.minWidth - totalHorizInset).coerceAtLeast(0)
                    val placeable = measurable.measure(
                        constraints.copy(minWidth = childMinW, maxWidth = childMaxW)
                    )
                    val totalW = (placeable.width + totalHorizInset).coerceAtLeast(constraints.minWidth)
                    val totalH = placeable.height + topPadPx + bottomPadPx + innerPadPx * 2
                    layout(totalW, totalH) {
                        placeable.placeRelative(outerMarginPx + innerPadPx, topPadPx + innerPadPx)
                    }
                }
                .drawBehind {
                    val b = unifiedBlendState.value.coerceIn(0f, 1f)
                    if (b > 0.005f) {
                        val outerMarginPx = (18f - 8f * b).dp.toPx()
                        val topPadPx = 2.dp.toPx()
                        val bottomPadPx = 6.dp.toPx()
                        val cornerPx = 24.dp.toPx()
                        val left = outerMarginPx
                        val top = topPadPx
                        val w = (size.width - outerMarginPx * 2f).coerceAtLeast(1f)
                        val h = (size.height - topPadPx - bottomPadPx).coerceAtLeast(1f)
                        drawRoundRect(
                            color = deckSurfaceTarget.copy(alpha = 0.94f * b),
                            topLeft = Offset(left, top),
                            size = Size(w, h),
                            cornerRadius = CornerRadius(cornerPx, cornerPx)
                        )
                        drawRoundRect(
                            color = deckBorderTarget.copy(alpha = 0.28f * b),
                            topLeft = Offset(left, top),
                            size = Size(w, h),
                            cornerRadius = CornerRadius(cornerPx, cornerPx),
                            style = Stroke(width = 1.dp.toPx())
                        )
                    }
                }
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Full 5x3 Scientific Panel (Single-pass Layout)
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

                    VirtualPhoneSciGrid(
                        rowHeight = fxRowHeight,
                        cellGap = fxRowGap,
                        previewInverse = previewInverse,
                        previewAngleUnit = previewAngleUnit,
                        sciRestingCorner = sciRestingCorner,
                        sciPressedCorner = sciPressedCorner,
                        sciLabelStyle = sciLabelStyle,
                        sciModeStyle = sciModeStyle,
                        modeBg = modeBg,
                        modePressedBg = modePressedBg,
                        modeFg = modeFg,
                        invActiveBg = invActiveBg,
                        invActiveFg = invActiveFg,
                        sciNormalBg = sciNormalBg,
                        sciPressedBg = sciPressedBg,
                        activeFuncBg = activeFuncBg,
                        activeFuncFg = activeFuncFg,
                        normalFg = colorScheme.onSurface,
                        fxAccentGlow = fxAccentGlow,
                        fxAllGlow = fxAllGlow,
                        fxInvGlow = fxInvGlow,
                        glowIntensity = state.glowIntensity,
                        keyPressEffect = state.keyPressEffect,
                        pressSparksEnabled = state.pressSparksEnabled,
                        expressiveTouchStyle = state.expressiveTouchStyle,
                        onToggleAngleUnit = onToggleAngleUnit,
                        onToggleInverse = onToggleInverse,
                        onAppendToken = onAppendToken,
                        onResetSample = onResetSample,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = if (unifiedActive) 7.dp else 10.dp)
                    )
                }

                AnimatedVisibility(
                    visible = unifiedActive,
                    enter = fadeIn(tween(180)),
                    exit = fadeOut(tween(120))
                ) {
                    HorizontalDivider(
                        color = colorScheme.outlineVariant.copy(alpha = 0.26f),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                    )
                }

                // Full 4x5 Standard Keypad Grid (Single-pass Layout)
                VirtualPhoneStdGrid(
                    state = state,
                    glowColor = glowColor,
                    unifiedBlendState = unifiedBlendState,
                    collapsedRowHeight = collapsedStdRowHeight,
                    expandedRowHeight = expandedStdRowHeight,
                    collapsedRowGap = collapsedStdRowGap,
                    expandedRowGap = expandedStdRowGap,
                    standardRestingCorner = standardRestingCorner,
                    standardPressedCorner = standardPressedCorner,
                    keypadTextScale = keypadTextScale,
                    operatorGlyphStyle = operatorGlyphStyle,
                    parenStyle = parenStyle,
                    onAppendToken = onAppendToken,
                    onAcOrReset = onAcOrReset,
                    onSmartParen = onSmartParen,
                    onBackspace = onBackspace,
                    onEquals = onEquals,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = if (unifiedActive) 4.dp else 0.dp)
                )
            }
        }
    }
}

@Composable
private fun VirtualPhoneSciGrid(
    rowHeight: Dp,
    cellGap: Dp,
    previewInverse: Boolean,
    previewAngleUnit: AngleUnit,
    sciRestingCorner: Dp,
    sciPressedCorner: Dp,
    sciLabelStyle: androidx.compose.ui.text.TextStyle,
    sciModeStyle: androidx.compose.ui.text.TextStyle,
    modeBg: Color,
    modePressedBg: Color,
    modeFg: Color,
    invActiveBg: Color,
    invActiveFg: Color,
    sciNormalBg: Color,
    sciPressedBg: Color,
    activeFuncBg: Color,
    activeFuncFg: Color,
    normalFg: Color,
    fxAccentGlow: Boolean,
    fxAllGlow: Boolean,
    fxInvGlow: Boolean,
    glowIntensity: Float,
    keyPressEffect: KeyPressEffect,
    pressSparksEnabled: Boolean,
    expressiveTouchStyle: ExpressiveTouchStyle,
    onToggleAngleUnit: () -> Unit,
    onToggleInverse: () -> Unit,
    onAppendToken: (String) -> Unit,
    onResetSample: () -> Unit,
    modifier: Modifier = Modifier
) {
    val onSin = remember(previewInverse, onAppendToken) {
        { onAppendToken(if (previewInverse) "sin⁻¹(" else "sin(") }
    }
    val onCos = remember(previewInverse, onAppendToken) {
        { onAppendToken(if (previewInverse) "cos⁻¹(" else "cos(") }
    }
    val onTan = remember(previewInverse, onAppendToken) {
        { onAppendToken(if (previewInverse) "tan⁻¹(" else "tan(") }
    }
    val onPi = remember(onAppendToken) { { onAppendToken("π") } }
    val onE = remember(onAppendToken) { { onAppendToken("e") } }
    val onPow = remember(onAppendToken) { { onAppendToken("^") } }
    val onLn = remember(previewInverse, onAppendToken) {
        { onAppendToken(if (previewInverse) "e^" else "ln(") }
    }
    val onLog = remember(previewInverse, onAppendToken) {
        { onAppendToken(if (previewInverse) "10^" else "log(") }
    }
    val onLParen = remember(onAppendToken) { { onAppendToken("(") } }
    val onRParen = remember(onAppendToken) { { onAppendToken(")") } }
    val onSqrt = remember(previewInverse, onAppendToken) {
        { onAppendToken(if (previewInverse) "^2" else "√(") }
    }
    val onFact = remember(onAppendToken) { { onAppendToken("!") } }

    Layout(
        modifier = modifier,
        content = {
            // Row 1: DEG/RAD, INV, sin, cos, tan
            ScientificCalcButton(
                label = previewAngleUnit.name,
                isActive = true,
                testTag = "preview_fx_angle",
                onClick = onToggleAngleUnit,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciModeStyle,
                containerColor = modeBg,
                pressedContainerColor = modePressedBg,
                contentColorOverride = modeFg,
                hasGlow = fxAccentGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = "INV",
                isActive = previewInverse,
                testTag = "preview_fx_inv",
                onClick = onToggleInverse,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciModeStyle,
                containerColor = if (previewInverse) invActiveBg else sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = if (previewInverse) invActiveFg else normalFg,
                hasGlow = fxInvGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = if (previewInverse) "sin⁻¹" else "sin",
                isActive = previewInverse,
                testTag = "preview_fx_r1_0",
                onClick = onSin,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = activeFuncBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = activeFuncFg,
                hasGlow = fxInvGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = if (previewInverse) "cos⁻¹" else "cos",
                isActive = previewInverse,
                testTag = "preview_fx_r1_1",
                onClick = onCos,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = activeFuncBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = activeFuncFg,
                hasGlow = fxInvGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = if (previewInverse) "tan⁻¹" else "tan",
                isActive = previewInverse,
                testTag = "preview_fx_r1_2",
                onClick = onTan,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = activeFuncBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = activeFuncFg,
                hasGlow = fxInvGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )

            // Row 2: π, e, xʸ, ln, log
            ScientificCalcButton(
                label = "π",
                isActive = false,
                testTag = "preview_fx_pi",
                onClick = onPi,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = normalFg,
                hasGlow = fxAllGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = "e",
                isActive = false,
                testTag = "preview_fx_e",
                onClick = onE,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = normalFg,
                hasGlow = fxAllGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = "xʸ",
                isActive = false,
                testTag = "preview_fx_pow",
                onClick = onPow,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = normalFg,
                hasGlow = fxAllGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = if (previewInverse) "eˣ" else "ln",
                isActive = previewInverse,
                testTag = "preview_fx_ln",
                onClick = onLn,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = activeFuncBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = activeFuncFg,
                hasGlow = fxInvGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = if (previewInverse) "10ˣ" else "log",
                isActive = previewInverse,
                testTag = "preview_fx_log",
                onClick = onLog,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = activeFuncBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = activeFuncFg,
                hasGlow = fxInvGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )

            // Row 3: (, ), √, x!, ±
            ScientificCalcButton(
                label = "(",
                isActive = false,
                testTag = "preview_fx_lparen",
                onClick = onLParen,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = normalFg,
                hasGlow = fxAllGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = ")",
                isActive = false,
                testTag = "preview_fx_rparen",
                onClick = onRParen,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = normalFg,
                hasGlow = fxAllGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = if (previewInverse) "x²" else "√",
                isActive = previewInverse,
                testTag = "preview_fx_sqrt",
                onClick = onSqrt,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = activeFuncBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = activeFuncFg,
                hasGlow = fxInvGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = "x!",
                isActive = false,
                testTag = "preview_fx_fact",
                onClick = onFact,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = normalFg,
                hasGlow = fxAllGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
            ScientificCalcButton(
                label = "±",
                isActive = false,
                testTag = "preview_fx_sign",
                onClick = onResetSample,
                restingCornerRadius = sciRestingCorner,
                pressedCornerRadius = sciPressedCorner,
                textStyle = sciLabelStyle,
                containerColor = sciNormalBg,
                pressedContainerColor = sciPressedBg,
                contentColorOverride = normalFg,
                hasGlow = fxAllGlow,
                glowIntensity = glowIntensity,
                keyPressEffect = keyPressEffect,
                pressSparksEnabled = pressSparksEnabled,
                expressiveTouchStyle = expressiveTouchStyle
            )
        }
    ) { measurables, constraints ->
        val cols = 5
        val rows = (measurables.size + cols - 1) / cols
        val gapPx = cellGap.roundToPx().coerceAtLeast(0)
        val rowHPx = rowHeight.roundToPx().coerceAtLeast(1)
        val totalGapW = (cols - 1) * gapPx
        val baseCellW = ((constraints.maxWidth - totalGapW) / cols).coerceAtLeast(1)
        val extraW = (constraints.maxWidth - totalGapW - baseCellW * cols).coerceAtLeast(0)

        val placeables = measurables.mapIndexed { idx, measurable ->
            val col = idx % cols
            val cellW = baseCellW + if (col < extraW) 1 else 0
            measurable.measure(Constraints.fixed(cellW, rowHPx))
        }

        val totalH = if (rows == 0) 0 else rows * rowHPx + (rows - 1) * gapPx
        layout(constraints.maxWidth, totalH) {
            var y = 0
            for (row in 0 until rows) {
                var x = 0
                for (col in 0 until cols) {
                    val idx = row * cols + col
                    if (idx < placeables.size) {
                        val p = placeables[idx]
                        p.placeRelative(x, y)
                        x += p.width + gapPx
                    }
                }
                y += rowHPx + gapPx
            }
        }
    }
}

@Composable
private fun VirtualPhoneStdGrid(
    state: LayoutPreviewState,
    glowColor: Color?,
    unifiedBlendState: State<Float>,
    collapsedRowHeight: Dp,
    expandedRowHeight: Dp,
    collapsedRowGap: Dp,
    expandedRowGap: Dp,
    standardRestingCorner: Dp,
    standardPressedCorner: Dp,
    keypadTextScale: Float,
    operatorGlyphStyle: androidx.compose.ui.text.TextStyle,
    parenStyle: androidx.compose.ui.text.TextStyle,
    onAppendToken: (String) -> Unit,
    onAcOrReset: () -> Unit,
    onSmartParen: () -> Unit,
    onBackspace: () -> Unit,
    onEquals: () -> Unit,
    modifier: Modifier = Modifier
) {
    val keyGlow = state.glowTarget == GlowTarget.ALL_KEYS
    val accentGlow = state.glowTarget != GlowTarget.OFF
    val stdColGap = 10.dp

    val onPercent = remember(onAppendToken) { { onAppendToken("%") } }
    val onDiv = remember(onAppendToken) { { onAppendToken("÷") } }
    val onMul = remember(onAppendToken) { { onAppendToken("×") } }
    val onSub = remember(onAppendToken) { { onAppendToken("−") } }
    val onAdd = remember(onAppendToken) { { onAppendToken("+") } }
    val onDot = remember(onAppendToken) { { onAppendToken(".") } }

    Layout(
        modifier = modifier,
        content = {
            // Row 1: AC, ( ), %, ÷
            ExpressiveCalcButton(
                label = "AC",
                role = CalcButtonRole.UTILITY,
                testTag = "preview_key_ac",
                onClick = onAcOrReset,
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
                onClick = onSmartParen,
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
                onClick = onPercent,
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
                onClick = onDiv,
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

            // Row 2: 7, 8, 9, ×
            VirtualPhoneDigitKey("7", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            VirtualPhoneDigitKey("8", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            VirtualPhoneDigitKey("9", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            ExpressiveCalcButton(
                label = "×",
                role = CalcButtonRole.OPERATOR,
                testTag = "preview_key_mul",
                onClick = onMul,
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

            // Row 3: 4, 5, 6, −
            VirtualPhoneDigitKey("4", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            VirtualPhoneDigitKey("5", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            VirtualPhoneDigitKey("6", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            ExpressiveCalcButton(
                label = "−",
                role = CalcButtonRole.OPERATOR,
                testTag = "preview_key_sub",
                onClick = onSub,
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

            // Row 4: 1, 2, 3, +
            VirtualPhoneDigitKey("1", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            VirtualPhoneDigitKey("2", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            VirtualPhoneDigitKey("3", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            ExpressiveCalcButton(
                label = "+",
                role = CalcButtonRole.OPERATOR,
                testTag = "preview_key_add",
                onClick = onAdd,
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

            // Row 5: 0, ., ⌫, =
            VirtualPhoneDigitKey("0", onAppendToken, state, glowColor, standardRestingCorner, standardPressedCorner, keypadTextScale)
            ExpressiveCalcButton(
                label = ".",
                role = CalcButtonRole.DIGIT,
                testTag = "preview_key_dot",
                onClick = onDot,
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
    ) { measurables, constraints ->
        val cols = 4
        val rows = (measurables.size + cols - 1) / cols
        val blend = unifiedBlendState.value.coerceIn(0f, 1f)
        val colGapPx = stdColGap.roundToPx().coerceAtLeast(0)
        val collapsedHPx = collapsedRowHeight.toPx()
        val expandedHPx = expandedRowHeight.toPx()
        val rowHPx = (collapsedHPx + (expandedHPx - collapsedHPx) * blend).roundToInt().coerceAtLeast(1)
        val collapsedGapPx = collapsedRowGap.toPx()
        val expandedGapPx = expandedRowGap.toPx()
        val rowGapPx = (collapsedGapPx + (expandedGapPx - collapsedGapPx) * blend).roundToInt().coerceAtLeast(0)

        val totalGapW = (cols - 1) * colGapPx
        val baseCellW = ((constraints.maxWidth - totalGapW) / cols).coerceAtLeast(1)
        val extraW = (constraints.maxWidth - totalGapW - baseCellW * cols).coerceAtLeast(0)

        val placeables = measurables.mapIndexed { idx, measurable ->
            val col = idx % cols
            val cellW = baseCellW + if (col < extraW) 1 else 0
            measurable.measure(Constraints.fixed(cellW, rowHPx))
        }

        val totalH = if (rows == 0) 0 else rows * rowHPx + (rows - 1) * rowGapPx
        layout(constraints.maxWidth, totalH) {
            var y = 0
            for (row in 0 until rows) {
                var x = 0
                for (col in 0 until cols) {
                    val idx = row * cols + col
                    if (idx < placeables.size) {
                        val p = placeables[idx]
                        p.placeRelative(x, y)
                        x += p.width + colGapPx
                    }
                }
                y += rowHPx + rowGapPx
            }
        }
    }
}

@Composable
private fun VirtualPhoneDigitKey(
    digit: String,
    onAppendToken: (String) -> Unit,
    state: LayoutPreviewState,
    glowColor: Color?,
    restingCorner: Dp,
    pressedCorner: Dp,
    keypadTextScale: Float
) {
    val onDigit = remember(digit, onAppendToken) { { onAppendToken(digit) } }
    ExpressiveCalcButton(
        label = digit,
        role = CalcButtonRole.DIGIT,
        testTag = "preview_key_$digit",
        onClick = onDigit,
        hasGlow = state.glowTarget == GlowTarget.ALL_KEYS,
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
