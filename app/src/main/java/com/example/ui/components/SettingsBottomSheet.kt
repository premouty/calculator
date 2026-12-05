package com.example.ui.components

import android.content.Context
import android.hardware.display.DisplayManager
import android.os.Build
import android.view.Display
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Circle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ColorLens
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.CropFree
import androidx.compose.material.icons.rounded.CropSquare
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Dialpad
import androidx.compose.material.icons.rounded.Flare
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Gradient
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Height
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.OpenInFull
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.RoundedCorner
import androidx.compose.material.icons.rounded.Tonality
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.ViewModule
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogWindowProvider
import com.example.R
import com.example.audio.CalcSoundType
import com.example.audio.HapticIntensity
import com.example.data.preferences.AppLanguage
import com.example.data.preferences.ButtonShapeStyle
import com.example.data.preferences.DisplayGlowStyle
import com.example.data.preferences.DynamicColorSource
import com.example.data.preferences.DynamicColorVibrancy
import com.example.data.preferences.ExpressiveTouchStyle
import com.example.data.preferences.GlowColorPreset
import com.example.data.preferences.GlowTarget
import com.example.data.preferences.KeyPressEffect
import com.example.data.preferences.ResultAnimStyle
import com.example.ui.CalculatorUiState
import com.example.ui.theme.DEFAULT_CUSTOM_ACCENT_ARGB
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.WithLocalizedResources
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin

private val ACCENT_PRESETS: List<Long> = listOf(
    DEFAULT_CUSTOM_ACCENT_ARGB, // Indigo (default)
    0xFF0D9488L, // Teal / Emerald
    0xFFD946EFL, // Orchid / Violet
    0xFFE11D48L, // Rose
    0xFFD97706L, // Amber
    0xFF0284C7L  // Ocean Blue
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsBottomSheet(
    state: CalculatorUiState,
    initialScrollIndex: Int = 0,
    initialScrollOffset: Int = 0,
    onDismiss: () -> Unit,
    onSaveScrollPosition: (Int, Int) -> Unit,
    onToggleVibrationExpanded: (Boolean) -> Unit,
    onToggleDynamicColorExpanded: (Boolean) -> Unit,
    onSelectDesignTab: (Int) -> Unit,
    onSelectAppLanguage: (AppLanguage) -> Unit,
    onToggleSound: () -> Unit,
    onChangeSoundVolume: (Float) -> Unit,
    onPreviewSoundVolume: () -> Unit,
    onToggleVibration: () -> Unit,
    onSelectHapticIntensity: (HapticIntensity) -> Unit,
    onToggleHapticAccentEquals: (Boolean) -> Unit,
    onTestHaptic: (CalcSoundType) -> Unit,
    onSelectThemeMode: (ThemeMode) -> Unit,
    onToggleDynamicColor: (Boolean) -> Unit,
    onSelectDynamicColorSource: (DynamicColorSource) -> Unit,
    onSelectDynamicColorVibrancy: (DynamicColorVibrancy) -> Unit,
    onToggleColorTintOperators: (Boolean) -> Unit,
    onToggleColorTintUtilities: (Boolean) -> Unit,
    onToggleColorTintDigits: (Boolean) -> Unit,
    onToggleColorTintFx: (Boolean) -> Unit,
    onSelectCustomAccentArgb: (Long) -> Unit,
    onSelectButtonShape: (ButtonShapeStyle) -> Unit,
    onChangeKeypadScale: (Float) -> Unit,
    onChangeFxScale: (Float) -> Unit,
    onSelectGlowTarget: (GlowTarget) -> Unit,
    onChangeGlowIntensity: (Float) -> Unit,
    onSelectResultAnimStyle: (ResultAnimStyle) -> Unit,
    onTogglePressSparks: (Boolean) -> Unit,
    onSelectExpressiveTouchStyle: (ExpressiveTouchStyle) -> Unit,
    onToggleGlowBreathing: (Boolean) -> Unit,
    onToggleLivePreview: (Boolean) -> Unit,
    onToggleAmbientDisplayGlow: (Boolean) -> Unit,
    onSelectDisplayGlowStyle: (DisplayGlowStyle) -> Unit,
    onChangeDisplayGlowIntensity: (Float) -> Unit,
    onSelectDisplayGlowColorPreset: (GlowColorPreset) -> Unit,
    onSelectDisplayGlowCustomArgb: (Long) -> Unit,
    onResetDefaults: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
        confirmValueChange = { targetValue -> targetValue != SheetValue.Hidden }
    )
    val listState = rememberLazyListState(
        initialFirstVisibleItemIndex = initialScrollIndex,
        initialFirstVisibleItemScrollOffset = initialScrollOffset
    )
    val scope = rememberCoroutineScope()
    val vibrationExpanded = state.settingsVibrationExpanded
    val dynamicColorExpanded = state.settingsDynamicColorExpanded

    // Persist scroll only when idle or closing — zero StateFlow recompositions while swiping at 120Hz
    LaunchedEffect(listState) {
        snapshotFlow { listState.isScrollInProgress }
            .collect { scrolling ->
                if (!scrolling) {
                    onSaveScrollPosition(
                        listState.firstVisibleItemIndex,
                        listState.firstVisibleItemScrollOffset
                    )
                }
            }
    }
    DisposableEffect(listState) {
        onDispose {
            onSaveScrollPosition(
                listState.firstVisibleItemIndex,
                listState.firstVisibleItemScrollOffset
            )
        }
    }

    // Unconditionally consume leftover scroll/fling inside the scrollable list so swiping
    // bottom-to-top in settings never spills into ModalBottomSheet swipe-to-dismiss.
    val blockSheetSwipeOverscroll = remember {
        object : NestedScrollConnection {
            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset = if (available.y != 0f) Offset(0f, available.y) else Offset.Zero

            override suspend fun onPostFling(
                consumed: Velocity,
                available: Velocity
            ): Velocity = if (available.y != 0f) Velocity(0f, available.y) else Velocity.Zero
        }
    }

    val resetSpin = remember { Animatable(0f) }
    val resetCardPulse = remember { Animatable(1f) }
    var justReset by remember { mutableStateOf(false) }

    val isScrolled by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 6
        }
    }
    val headerDividerAlphaState = animateFloatAsState(
        targetValue = if (isScrolled) 1f else 0f,
        animationSpec = tween(durationMillis = 150),
        label = "settings_header_divider_alpha"
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        dragHandle = null,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        modifier = Modifier.testTag("settings_modal_sheet")
    ) {
        WithLocalizedResources {
        val sheetView = LocalView.current
        LaunchedEffect(sheetView) {
            val dialogWindow = (sheetView.parent as? DialogWindowProvider)?.window
            if (dialogWindow != null) {
                runCatching {
                    val dm = sheetView.context.getSystemService(Context.DISPLAY_SERVICE) as? DisplayManager
                    val activeDisplay = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                        runCatching { sheetView.display }.getOrNull()
                    } else {
                        null
                    } ?: dm?.getDisplay(Display.DEFAULT_DISPLAY)
                    val currentMode = activeDisplay?.mode
                    val supportedModes = activeDisplay?.supportedModes
                    if (currentMode != null && !supportedModes.isNullOrEmpty()) {
                        val bestMode = supportedModes
                            .filter {
                                it.physicalWidth == currentMode.physicalWidth &&
                                    it.physicalHeight == currentMode.physicalHeight
                            }
                            .maxByOrNull { it.refreshRate }
                            ?: currentMode
                        val params = dialogWindow.attributes
                        if (params.preferredDisplayModeId != bestMode.modeId ||
                            params.preferredRefreshRate != bestMode.refreshRate
                        ) {
                            params.preferredDisplayModeId = bestMode.modeId
                            params.preferredRefreshRate = bestMode.refreshRate
                            dialogWindow.attributes = params
                        }
                    }
                }
            }
        }

        val localeKey = LocalConfiguration.current.locales.toLanguageTags()
        key(state.appLanguage, localeKey) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Sticky Header: stays pinned when user swipes/scrolls down through settings
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .draggable(
                        state = rememberDraggableState {},
                        orientation = Orientation.Vertical
                    )
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
                        .padding(top = 20.dp, bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Tune,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Text(
                            text = stringResource(R.string.settings_title),
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    val closeInteraction = remember { MutableInteractionSource() }
                    val closePressed by closeInteraction.collectIsPressedAsState()
                    val closeCornerState = animateDpAsState(
                        targetValue = if (closePressed) 12.dp else 20.dp,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "close_btn_corner"
                    )
                    val closeScaleState = animateFloatAsState(
                        targetValue = if (closePressed) 0.90f else 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "close_btn_scale"
                    )
                    val closeShape = rememberDynamicRoundedShape(closeCornerState)
                    val closeContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                    val closeBorderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .minimumInteractiveComponentSize()
                            .graphicsLayer {
                                val s = closeScaleState.value
                                scaleX = s
                                scaleY = s
                            }
                            .clip(closeShape)
                            .drawBehind { drawRect(closeContainerColor) }
                            .border(1.dp, closeBorderColor, closeShape)
                            .clickable(
                                interactionSource = closeInteraction,
                                indication = androidx.compose.material3.ripple(),
                                onClick = onDismiss
                            )
                            .testTag("settings_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cd_close),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.26f),
                    modifier = Modifier.graphicsLayer {
                        alpha = headerDividerAlphaState.value
                    }
                )
            }

            val layoutPreviewState = remember(state) { state.toLayoutPreviewState() }
            val designTab = state.settingsDesignTab.coerceIn(0, 1)

            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    top = 10.dp,
                    bottom = 18.dp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .nestedScroll(blockSheetSwipeOverscroll)
                    .graphicsLayer {
                        val s = resetCardPulse.value
                        scaleX = s
                        scaleY = s
                    }
            ) {
                // Section 1: Sound & Haptic Feedback
                item(key = "feedback_header", contentType = "section_header") {
                    SettingsSectionHeader(
                        title = stringResource(R.string.settings_section_feedback),
                        topSpacing = 0.dp
                    )
                }

                item(key = "feedback_sound", contentType = "switch_slider") {
                    SettingsGroupedCardSlice(position = GroupedCardPosition.TOP) {
                        SettingsSwitchRow(
                            icon = if (state.isSoundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                            title = stringResource(R.string.feedback_sound_label),
                            checked = state.isSoundEnabled,
                            onToggle = onToggleSound,
                            testTag = "settings_sound_switch"
                        )

                        AnimatedVisibility(
                            visible = state.isSoundEnabled,
                            enter = fadeIn(tween(180)) + expandVertically(
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioNoBouncy,
                                    stiffness = Spring.StiffnessMediumLow
                                )
                            ),
                            exit = fadeOut(tween(140)) + shrinkVertically()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.GraphicEq,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = stringResource(R.string.settings_sound_volume_title),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.surfaceContainerHigh
                                    ) {
                                        Text(
                                            text = "${(state.soundVolume * 100f).roundToInt()}%",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                                Slider(
                                    value = state.soundVolume,
                                    onValueChange = onChangeSoundVolume,
                                    onValueChangeFinished = onPreviewSoundVolume,
                                    valueRange = 0.05f..1.0f,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("settings_sound_volume_slider")
                                )
                            }
                        }
                    }
                }

                item(key = "feedback_vibration", contentType = "expandable_switch") {
                    SettingsGroupedCardSlice(
                        position = GroupedCardPosition.BOTTOM,
                        showTopDivider = true
                    ) {
                        SettingsVibrationSection(
                            isVibrationEnabled = state.isVibrationEnabled,
                            vibrationExpanded = vibrationExpanded,
                            hapticIntensity = state.hapticIntensity,
                            hapticAccentEquals = state.hapticAccentEquals,
                            onToggleVibration = onToggleVibration,
                            onToggleVibrationExpanded = remember(onToggleVibrationExpanded, vibrationExpanded) {
                                { onToggleVibrationExpanded(!vibrationExpanded) }
                            },
                            onSelectHapticIntensity = onSelectHapticIntensity,
                            onToggleHapticAccentEquals = onToggleHapticAccentEquals,
                            onTestHaptic = onTestHaptic
                        )
                    }
                }

                // Compact Language Selector Card
                item(key = "section_language", contentType = "language_card") {
                    Box(modifier = Modifier.padding(top = 14.dp)) {
                        SettingsLanguageSection(
                            selectedLanguage = state.appLanguage,
                            onSelectLanguage = onSelectAppLanguage
                        )
                    }
                }

                // Unified Section 2: Appearance, Shape & Live Mockup (granular lazy slices)
                item(key = "design_header", contentType = "section_header") {
                    SettingsSectionHeader(
                        title = stringResource(R.string.settings_subsection_design_layout)
                    )
                }

                item(key = "design_preview", contentType = "layout_preview") {
                    SettingsGroupedCardSlice(position = GroupedCardPosition.TOP) {
                        PanelLayoutPreviewCard(state = layoutPreviewState)
                    }
                }

                item(key = "design_tabs", contentType = "tab_bar") {
                    SettingsGroupedCardSlice(
                        position = GroupedCardPosition.MIDDLE,
                        showTopDivider = true
                    ) {
                        val selectAppearanceTab = remember(onSelectDesignTab) { { onSelectDesignTab(0) } }
                        val selectShapeTab = remember(onSelectDesignTab) { { onSelectDesignTab(1) } }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(4.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                SettingsChoicePill(
                                    label = stringResource(R.string.settings_design_tab_appearance),
                                    icon = Icons.Rounded.Palette,
                                    selected = designTab == 0,
                                    onClick = selectAppearanceTab,
                                    modifier = Modifier.weight(1f),
                                    testTag = "settings_design_tab_appearance"
                                )
                                SettingsChoicePill(
                                    label = stringResource(R.string.settings_design_tab_shape),
                                    icon = Icons.Rounded.RoundedCorner,
                                    selected = designTab == 1,
                                    onClick = selectShapeTab,
                                    modifier = Modifier.weight(1f),
                                    testTag = "settings_design_tab_shape"
                                )
                            }
                        }
                    }
                }

                if (designTab == 0) {
                    item(key = "design_theme_mode", contentType = "choice_row") {
                        SettingsGroupedCardSlice(position = GroupedCardPosition.MIDDLE) {
                            val selectDark = remember(onSelectThemeMode) { { onSelectThemeMode(ThemeMode.DARK) } }
                            val selectLight = remember(onSelectThemeMode) { { onSelectThemeMode(ThemeMode.LIGHT) } }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.settings_theme_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    SettingsChoicePill(
                                        label = stringResource(R.string.theme_dark),
                                        icon = Icons.Rounded.DarkMode,
                                        selected = state.themeMode == ThemeMode.DARK,
                                        onClick = selectDark,
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_theme_dark"
                                    )
                                    SettingsChoicePill(
                                        label = stringResource(R.string.theme_light),
                                        icon = Icons.Rounded.LightMode,
                                        selected = state.themeMode == ThemeMode.LIGHT,
                                        onClick = selectLight,
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_theme_light"
                                    )
                                }
                            }
                        }
                    }

                    item(key = "design_dynamic_color", contentType = "expandable_switch") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.MIDDLE,
                            showTopDivider = true
                        ) {
                            SettingsDynamicColorSection(
                                useDynamicColor = state.useDynamicColor,
                                dynamicColorExpanded = dynamicColorExpanded,
                                dynamicColorSource = state.dynamicColorSource,
                                dynamicColorVibrancy = state.dynamicColorVibrancy,
                                onToggleDynamicColor = remember(onToggleDynamicColor, state.useDynamicColor) {
                                    { onToggleDynamicColor(!state.useDynamicColor) }
                                },
                                onToggleDynamicColorExpanded = remember(onToggleDynamicColorExpanded, dynamicColorExpanded) {
                                    { onToggleDynamicColorExpanded(!dynamicColorExpanded) }
                                },
                                onSelectDynamicColorSource = onSelectDynamicColorSource,
                                onSelectDynamicColorVibrancy = onSelectDynamicColorVibrancy
                            )

                            AnimatedVisibility(
                                visible = !state.useDynamicColor,
                                enter = fadeIn(tween(200)) + expandVertically(
                                    animationSpec = spring(
                                        dampingRatio = Spring.DampingRatioNoBouncy,
                                        stiffness = Spring.StiffnessMediumLow
                                    )
                                ),
                                exit = fadeOut(tween(150)) + shrinkVertically()
                            ) {
                                CustomAccentColorEditor(
                                    selectedAccentArgb = state.customAccentArgb,
                                    onSelectAccentArgb = onSelectCustomAccentArgb
                                )
                            }
                        }
                    }

                    item(key = "design_color_tints", contentType = "choice_grid") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.MIDDLE,
                            showTopDivider = true
                        ) {
                            val toggleDigits = remember(onToggleColorTintDigits, state.colorTintDigits) {
                                { onToggleColorTintDigits(!state.colorTintDigits) }
                            }
                            val toggleOps = remember(onToggleColorTintOperators, state.colorTintOperators) {
                                { onToggleColorTintOperators(!state.colorTintOperators) }
                            }
                            val toggleUtils = remember(onToggleColorTintUtilities, state.colorTintUtilities) {
                                { onToggleColorTintUtilities(!state.colorTintUtilities) }
                            }
                            val toggleFx = remember(onToggleColorTintFx, state.colorTintFx) {
                                { onToggleColorTintFx(!state.colorTintFx) }
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.settings_color_buttons_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    SettingsChoicePill(
                                        label = stringResource(R.string.settings_color_buttons_digits),
                                        icon = if (state.colorTintDigits) Icons.Rounded.CheckCircle else Icons.Rounded.Dialpad,
                                        selected = state.colorTintDigits,
                                        onClick = toggleDigits,
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_color_tint_digits"
                                    )
                                    SettingsChoicePill(
                                        label = stringResource(R.string.settings_color_buttons_operators),
                                        icon = if (state.colorTintOperators) Icons.Rounded.CheckCircle else Icons.Rounded.Calculate,
                                        selected = state.colorTintOperators,
                                        onClick = toggleOps,
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_color_tint_operators"
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    SettingsChoicePill(
                                        label = stringResource(R.string.settings_color_buttons_utilities),
                                        icon = if (state.colorTintUtilities) Icons.Rounded.CheckCircle else Icons.Rounded.Backspace,
                                        selected = state.colorTintUtilities,
                                        onClick = toggleUtils,
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_color_tint_utilities"
                                    )
                                    SettingsChoicePill(
                                        label = stringResource(R.string.settings_color_buttons_fx),
                                        icon = if (state.colorTintFx) Icons.Rounded.CheckCircle else Icons.Rounded.Functions,
                                        selected = state.colorTintFx,
                                        onClick = toggleFx,
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_color_tint_fx"
                                    )
                                }
                            }
                        }
                    }

                    item(key = "design_live_preview", contentType = "switch_row") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.BOTTOM,
                            showTopDivider = true
                        ) {
                            SettingsSwitchRow(
                                icon = Icons.Rounded.Visibility,
                                title = stringResource(R.string.settings_live_preview_title),
                                subtitle = stringResource(R.string.settings_live_preview_subtitle),
                                checked = state.showLivePreview,
                                onToggle = remember(onToggleLivePreview, state.showLivePreview) {
                                    { onToggleLivePreview(!state.showLivePreview) }
                                },
                                testTag = "settings_live_preview_switch"
                            )
                        }
                    }
                } else {
                    item(key = "design_button_shape", contentType = "choice_row") {
                        SettingsGroupedCardSlice(position = GroupedCardPosition.MIDDLE) {
                            val pillLabel = stringResource(R.string.settings_shape_pill)
                            val squircleLabel = stringResource(R.string.settings_shape_squircle)
                            val sharpLabel = stringResource(R.string.settings_shape_sharp)
                            val shapeOptions = remember(pillLabel, squircleLabel, sharpLabel) {
                                listOf(
                                    Triple(ButtonShapeStyle.PILL, pillLabel, Icons.Rounded.Circle),
                                    Triple(ButtonShapeStyle.SQUIRCLE, squircleLabel, Icons.Rounded.RoundedCorner),
                                    Triple(ButtonShapeStyle.SHARP, sharpLabel, Icons.Rounded.CropSquare)
                                )
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.RoundedCorner,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = stringResource(R.string.settings_button_shape_title),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    shapeOptions.forEach { (style, label, icon) ->
                                        SettingsChoicePill(
                                            label = label,
                                            icon = icon,
                                            selected = state.buttonShapeStyle == style,
                                            onClick = remember(onSelectButtonShape, style) {
                                                { onSelectButtonShape(style) }
                                            },
                                            modifier = Modifier.weight(1f),
                                            testTag = "settings_button_shape_${style.name.lowercase()}"
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item(key = "design_keypad_scale", contentType = "slider_row") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.MIDDLE,
                            showTopDivider = true
                        ) {
                            SettingsScaleSliderRow(
                                icon = Icons.Rounded.ViewModule,
                                title = stringResource(R.string.settings_keypad_size_title),
                                value = state.keypadScale,
                                valueRange = 0.80f..1.18f,
                                onValueChange = onChangeKeypadScale,
                                testTag = "settings_keypad_scale_slider"
                            )
                        }
                    }

                    item(key = "design_fx_scale", contentType = "slider_row") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.BOTTOM,
                            showTopDivider = true
                        ) {
                            SettingsScaleSliderRow(
                                icon = Icons.Rounded.Functions,
                                title = stringResource(R.string.settings_fx_size_title),
                                value = state.fxScale,
                                valueRange = 0.78f..1.25f,
                                onValueChange = onChangeFxScale,
                                testTag = "settings_fx_scale_slider"
                            )
                        }
                    }
                }

                // Hub Subsection B: Key Backlight & Display Glow Variations
                item(key = "glow_header", contentType = "section_header") {
                    SettingsSectionHeader(
                        title = stringResource(R.string.settings_subsection_glow_display)
                    )
                }

                item(key = "glow_keys", contentType = "choice_slider") {
                    SettingsGroupedCardSlice(position = GroupedCardPosition.TOP) {
                        val accentsLabel = stringResource(R.string.settings_glow_target_accents)
                        val allLabel = stringResource(R.string.settings_glow_target_all)
                        val offLabel = stringResource(R.string.settings_glow_target_off)
                        val glowTargetOptions = remember(accentsLabel, allLabel, offLabel) {
                            listOf(
                                Triple(GlowTarget.ACCENT_KEYS, accentsLabel, Icons.Rounded.Flare),
                                Triple(GlowTarget.ALL_KEYS, allLabel, Icons.Rounded.AutoAwesome),
                                Triple(GlowTarget.OFF, offLabel, Icons.Rounded.VisibilityOff)
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Flare,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = stringResource(R.string.settings_glow_target_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                glowTargetOptions.forEach { (target, label, icon) ->
                                    SettingsChoicePill(
                                        label = label,
                                        icon = icon,
                                        selected = state.glowTarget == target,
                                        onClick = remember(onSelectGlowTarget, target) {
                                            { onSelectGlowTarget(target) }
                                        },
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_glow_target_${target.name.lowercase()}"
                                    )
                                }
                            }
                        }

                        AnimatedVisibility(
                            visible = state.glowTarget != GlowTarget.OFF,
                            enter = fadeIn(tween(180)) + expandVertically(
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioNoBouncy,
                                    stiffness = Spring.StiffnessMediumLow
                                )
                            ),
                            exit = fadeOut(tween(140)) + shrinkVertically()
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                SettingsCardDivider()

                                SettingsScaleSliderRow(
                                    icon = Icons.Rounded.Height,
                                    title = stringResource(R.string.settings_glow_intensity_title),
                                    value = state.glowIntensity,
                                    valueRange = 0.35f..1.65f,
                                    onValueChange = onChangeGlowIntensity,
                                    testTag = "settings_glow_intensity_slider"
                                )
                            }
                        }
                    }
                }

                item(key = "glow_ambient_toggle", contentType = "switch_row") {
                    SettingsGroupedCardSlice(
                        position = if (state.ambientDisplayGlow) {
                            GroupedCardPosition.MIDDLE
                        } else {
                            GroupedCardPosition.BOTTOM
                        },
                        showTopDivider = true
                    ) {
                        SettingsSwitchRow(
                            icon = Icons.Rounded.AutoAwesome,
                            title = stringResource(R.string.settings_ambient_glow_title),
                            subtitle = stringResource(R.string.settings_ambient_glow_subtitle),
                            checked = state.ambientDisplayGlow,
                            onToggle = remember(onToggleAmbientDisplayGlow, state.ambientDisplayGlow) {
                                { onToggleAmbientDisplayGlow(!state.ambientDisplayGlow) }
                            },
                            testTag = "settings_ambient_glow_switch"
                        )
                    }
                }

                if (state.ambientDisplayGlow) {
                    item(key = "glow_ambient_style", contentType = "choice_row") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.MIDDLE,
                            showTopDivider = true
                        ) {
                            val auroraLabel = stringResource(R.string.settings_display_glow_aurora)
                            val neonLabel = stringResource(R.string.settings_display_glow_neon_frame)
                            val horizonLabel = stringResource(R.string.settings_display_glow_horizon)
                            val displayGlowStyleOptions = remember(auroraLabel, neonLabel, horizonLabel) {
                                listOf(
                                    Triple(DisplayGlowStyle.AURORA, auroraLabel, Icons.Rounded.AutoAwesome),
                                    Triple(DisplayGlowStyle.NEON_FRAME, neonLabel, Icons.Rounded.CropFree),
                                    Triple(DisplayGlowStyle.BOTTOM_HORIZON, horizonLabel, Icons.Rounded.Gradient)
                                )
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.settings_display_glow_style_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    displayGlowStyleOptions.forEach { (glowStyle, label, icon) ->
                                        SettingsChoicePill(
                                            label = label,
                                            icon = icon,
                                            selected = state.displayGlowStyle == glowStyle,
                                            onClick = remember(onSelectDisplayGlowStyle, glowStyle) {
                                                { onSelectDisplayGlowStyle(glowStyle) }
                                            },
                                            modifier = Modifier.weight(1f),
                                            testTag = "settings_display_glow_${glowStyle.name.lowercase()}"
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item(key = "glow_ambient_intensity", contentType = "slider_row") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.MIDDLE,
                            showTopDivider = true
                        ) {
                            SettingsScaleSliderRow(
                                icon = Icons.Rounded.Flare,
                                title = stringResource(R.string.settings_display_glow_intensity_title),
                                value = state.displayGlowIntensity,
                                valueRange = 0.40f..2.0f,
                                onValueChange = onChangeDisplayGlowIntensity,
                                testTag = "settings_display_glow_intensity_slider"
                            )
                        }
                    }

                    item(key = "glow_ambient_color", contentType = "color_picker") {
                        SettingsGroupedCardSlice(
                            position = GroupedCardPosition.BOTTOM,
                            showTopDivider = true
                        ) {
                            DisplayGlowColorEditor(
                                title = stringResource(R.string.settings_display_glow_color_title),
                                selectedPreset = state.displayGlowColorPreset,
                                customArgb = state.displayGlowCustomArgb,
                                onSelectPreset = onSelectDisplayGlowColorPreset,
                                onSelectCustomArgb = onSelectDisplayGlowCustomArgb,
                                testTagPrefix = "settings_display_glow_color"
                            )
                        }
                    }
                }

                // Hub Subsection C: Animations & Effects
                item(key = "anim_header", contentType = "section_header") {
                    SettingsSectionHeader(
                        title = stringResource(R.string.settings_subsection_animations)
                    )
                }

                item(key = "anim_result_grid", contentType = "anim_tile_grid") {
                    SettingsGroupedCardSlice(position = GroupedCardPosition.TOP) {
                        val slideLabel = stringResource(R.string.settings_result_anim_slide)
                        val popLabel = stringResource(R.string.settings_result_anim_pop)
                        val shimmerLabel = stringResource(R.string.settings_result_anim_shimmer)
                        val focusLabel = stringResource(R.string.settings_result_anim_focus)
                        val glideLabel = stringResource(R.string.settings_result_anim_glide)
                        val flipLabel = stringResource(R.string.settings_result_anim_flip)
                        val resultAnimRow1 = remember(slideLabel, popLabel, shimmerLabel) {
                            listOf(
                                ResultAnimStyle.SLIDE_UP to slideLabel,
                                ResultAnimStyle.ELASTIC_POP to popLabel,
                                ResultAnimStyle.SHIMMER_SWEEP to shimmerLabel
                            )
                        }
                        val resultAnimRow2 = remember(focusLabel, glideLabel, flipLabel) {
                            listOf(
                                ResultAnimStyle.ZOOM_FOCUS to focusLabel,
                                ResultAnimStyle.GLIDE_RIGHT to glideLabel,
                                ResultAnimStyle.FLIP_REVEAL to flipLabel
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp)
                                .padding(top = 12.dp, bottom = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoFixHigh,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                    Text(
                                        text = stringResource(R.string.settings_result_anim_title),
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                resultAnimRow1.forEach { (style, label) ->
                                    ResultAnimOptionTile(
                                        style = style,
                                        label = label,
                                        selected = state.resultAnimStyle == style,
                                        onClick = remember(onSelectResultAnimStyle, style) {
                                            { onSelectResultAnimStyle(style) }
                                        },
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_result_anim_${style.name.lowercase()}"
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                resultAnimRow2.forEach { (style, label) ->
                                    ResultAnimOptionTile(
                                        style = style,
                                        label = label,
                                        selected = state.resultAnimStyle == style,
                                        onClick = remember(onSelectResultAnimStyle, style) {
                                            { onSelectResultAnimStyle(style) }
                                        },
                                        modifier = Modifier.weight(1f),
                                        testTag = "settings_result_anim_${style.name.lowercase()}"
                                    )
                                }
                            }
                        }
                    }
                }

                item(key = "anim_result_preview", contentType = "anim_preview_stage") {
                    SettingsGroupedCardSlice(position = GroupedCardPosition.MIDDLE) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp)
                                .padding(top = 4.dp, bottom = 12.dp)
                        ) {
                            ResultAnimPreviewStage(style = state.resultAnimStyle)
                        }
                    }
                }

                item(key = "anim_sparks_toggle", contentType = "switch_row") {
                    SettingsGroupedCardSlice(
                        position = GroupedCardPosition.MIDDLE,
                        showTopDivider = true
                    ) {
                        SettingsSwitchRow(
                            icon = Icons.Rounded.TouchApp,
                            title = stringResource(R.string.settings_press_sparks_title),
                            subtitle = stringResource(R.string.settings_press_sparks_subtitle),
                            checked = state.pressSparksEnabled,
                            onToggle = remember(onTogglePressSparks, state.pressSparksEnabled) {
                                { onTogglePressSparks(!state.pressSparksEnabled) }
                            },
                            testTag = "settings_press_sparks_switch"
                        )
                    }
                }

                if (state.pressSparksEnabled) {
                    item(key = "anim_sparks_grid", contentType = "anim_tile_grid") {
                        SettingsGroupedCardSlice(position = GroupedCardPosition.MIDDLE) {
                            val haloLabel = stringResource(R.string.settings_press_sparks_halo)
                            val petalLabel = stringResource(R.string.settings_press_sparks_petal)
                            val waveLabel = stringResource(R.string.settings_press_sparks_wave)
                            val capsulesLabel = stringResource(R.string.settings_press_sparks_capsules)
                            val cloverLabel = stringResource(R.string.settings_press_sparks_clover)
                            val prismLabel = stringResource(R.string.settings_press_sparks_prism)
                            val row1 = remember(haloLabel, petalLabel, waveLabel) {
                                listOf(
                                    ExpressiveTouchStyle.TONAL_HALO to haloLabel,
                                    ExpressiveTouchStyle.FLOWER_MORPH to petalLabel,
                                    ExpressiveTouchStyle.SPRING_WAVE to waveLabel
                                )
                            }
                            val row2 = remember(capsulesLabel, cloverLabel, prismLabel) {
                                listOf(
                                    ExpressiveTouchStyle.CAPSULE_BURST to capsulesLabel,
                                    ExpressiveTouchStyle.CLOVER_BLOOM to cloverLabel,
                                    ExpressiveTouchStyle.PRISM_SHIMMER to prismLabel
                                )
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp)
                                    .padding(bottom = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.settings_press_sparks_style_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    row1.forEach { (style, label) ->
                                        ExpressiveEffectOptionTile(
                                            style = style,
                                            label = label,
                                            selected = state.expressiveTouchStyle == style,
                                            onClick = remember(onSelectExpressiveTouchStyle, style) {
                                                { onSelectExpressiveTouchStyle(style) }
                                            },
                                            modifier = Modifier.weight(1f),
                                            testTag = "settings_press_spark_${style.name.lowercase()}"
                                        )
                                    }
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    row2.forEach { (style, label) ->
                                        ExpressiveEffectOptionTile(
                                            style = style,
                                            label = label,
                                            selected = state.expressiveTouchStyle == style,
                                            onClick = remember(onSelectExpressiveTouchStyle, style) {
                                                { onSelectExpressiveTouchStyle(style) }
                                            },
                                            modifier = Modifier.weight(1f),
                                            testTag = "settings_press_spark_${style.name.lowercase()}"
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item(key = "anim_sparks_preview", contentType = "touch_preview_stage") {
                        SettingsGroupedCardSlice(position = GroupedCardPosition.MIDDLE) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp)
                                    .padding(bottom = 12.dp)
                            ) {
                                ExpressiveTouchPreviewStage(
                                    buttonShapeStyle = state.buttonShapeStyle,
                                    glowColorPreset = state.glowColorPreset,
                                    glowTarget = state.glowTarget,
                                    glowIntensity = state.glowIntensity,
                                    colorTintDigits = state.colorTintDigits,
                                    keyPressEffect = state.keyPressEffect,
                                    expressiveTouchStyle = state.expressiveTouchStyle
                                )
                            }
                        }
                    }
                }

                item(key = "anim_breathing", contentType = "switch_row") {
                    SettingsGroupedCardSlice(
                        position = GroupedCardPosition.BOTTOM,
                        showTopDivider = true
                    ) {
                        SettingsSwitchRow(
                            icon = Icons.Rounded.Flare,
                            title = stringResource(R.string.settings_glow_breathing_title),
                            subtitle = stringResource(R.string.settings_glow_breathing_subtitle),
                            checked = state.glowBreathingEnabled,
                            onToggle = remember(onToggleGlowBreathing, state.glowBreathingEnabled) {
                                { onToggleGlowBreathing(!state.glowBreathingEnabled) }
                            },
                            testTag = "settings_glow_breathing_switch"
                        )
                    }
                }

                // Animated Reset Pill
                item(key = "section_reset", contentType = "reset_button") {
                    val resetInteraction = remember { MutableInteractionSource() }
                    val resetPressed by resetInteraction.collectIsPressedAsState()
                    val resetCornerState = animateDpAsState(
                        targetValue = if (resetPressed) 13.dp else 23.dp,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "reset_pill_corner"
                    )
                    val resetScaleState = animateFloatAsState(
                        targetValue = if (resetPressed) 0.95f else 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "reset_pill_press_scale"
                    )
                    val resetBgState = animateColorAsState(
                        targetValue = if (justReset) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerHighest
                        },
                        animationSpec = tween(220),
                        label = "reset_pill_bg"
                    )
                    val confirmedResetFg = if (MaterialTheme.colorScheme.primary.luminance() > 0.46f) {
                        Color(0xFF14161D)
                    } else {
                        Color.White
                    }
                    val resetFg by animateColorAsState(
                        targetValue = if (justReset) {
                            confirmedResetFg
                        } else {
                            MaterialTheme.colorScheme.primary
                        },
                        animationSpec = tween(220),
                        label = "reset_pill_fg"
                    )
                    val resetShape = rememberDynamicRoundedShape(resetCornerState)
                    val resetBorderColor = if (justReset) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.34f)
                    }
                    val resetBorderWidth = if (justReset) 1.5.dp else 1.2.dp

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(top = 14.dp, bottom = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .height(46.dp)
                                .minimumInteractiveComponentSize()
                                .graphicsLayer {
                                    val s = resetScaleState.value
                                    scaleX = s
                                    scaleY = s
                                }
                                .clip(resetShape)
                                .drawBehind { drawRect(resetBgState.value) }
                                .border(resetBorderWidth, resetBorderColor, resetShape)
                                .clickable(
                                    interactionSource = resetInteraction,
                                    indication = androidx.compose.material3.ripple()
                                ) {
                                    onResetDefaults()
                                    scope.launch {
                                        justReset = true
                                        launch {
                                            val start = resetSpin.value
                                            resetSpin.animateTo(
                                                targetValue = start - 360f,
                                                animationSpec = spring(
                                                    dampingRatio = 0.65f,
                                                    stiffness = Spring.StiffnessMediumLow
                                                )
                                            )
                                        }
                                        launch {
                                            resetCardPulse.animateTo(
                                                0.985f,
                                                tween(95, easing = CubicBezierEasing(0.2f, 0f, 0.4f, 1f))
                                            )
                                            resetCardPulse.animateTo(
                                                1f,
                                                spring(
                                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                                    stiffness = Spring.StiffnessMedium
                                                )
                                            )
                                        }
                                        delay(950L)
                                        justReset = false
                                    }
                                }
                                .testTag("settings_reset_defaults_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                AnimatedContent(
                                    targetState = justReset,
                                    transitionSpec = {
                                        (fadeIn(tween(180)) + scaleIn(initialScale = 0.6f)) togetherWith
                                            (fadeOut(tween(120)) + scaleOut(targetScale = 0.6f))
                                    },
                                    label = "reset_icon_state"
                                ) { resetConfirmed ->
                                    if (resetConfirmed) {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = null,
                                            tint = resetFg,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Rounded.RestartAlt,
                                            contentDescription = null,
                                            tint = resetFg,
                                            modifier = Modifier
                                                .size(18.dp)
                                                .graphicsLayer { rotationZ = resetSpin.value }
                                        )
                                    }
                                }
                                AnimatedContent(
                                    targetState = justReset,
                                    transitionSpec = {
                                        fadeIn(tween(180)) togetherWith fadeOut(tween(120))
                                    },
                                    label = "reset_text_state"
                                ) { resetConfirmed ->
                                    Text(
                                        text = stringResource(
                                            if (resetConfirmed) R.string.settings_reset_done else R.string.settings_reset_defaults
                                        ),
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                                        color = resetFg
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        }
        }
    }
}

@Composable
private fun CustomAccentColorEditor(
    selectedAccentArgb: Long,
    onSelectAccentArgb: (Long) -> Unit
) {
    val isPresetColor = remember(selectedAccentArgb) {
        ACCENT_PRESETS.any { it == selectedAccentArgb }
    }
    var customExpanded by remember { mutableStateOf(!isPresetColor) }
    androidx.compose.runtime.LaunchedEffect(isPresetColor) {
        if (!isPresetColor) {
            customExpanded = true
        }
    }

    val activeColor = Color(selectedAccentArgb.toInt())
    val hexLabel = remember(selectedAccentArgb) {
        String.format("#%06X", selectedAccentArgb and 0xFFFFFFL)
    }
    val recommendedEntries = remember(customExpanded, selectedAccentArgb, onSelectAccentArgb) {
        ACCENT_PRESETS.map { presetArgb ->
            ColorSwatchItem(
                key = presetArgb.toString(16),
                color = Color(presetArgb.toInt()),
                selected = !customExpanded && presetArgb == selectedAccentArgb,
                testTag = "settings_color_preset_${presetArgb.toString(16)}",
                onClick = {
                    customExpanded = false
                    onSelectAccentArgb(presetArgb)
                }
            )
        }
    }
    val onSelectCustom = remember { { customExpanded = true } }
    val onSliderColorChanged = remember(onSelectAccentArgb) {
        { argb: Long ->
            customExpanded = true
            onSelectAccentArgb(argb)
        }
    }

    ExpressiveColorPickerBlock(
        title = stringResource(R.string.settings_custom_color_title),
        badgeText = hexLabel,
        badgePrimaryColor = activeColor,
        badgeSecondaryColor = activeColor,
        recommendedEntries = recommendedEntries,
        customSelected = customExpanded,
        onSelectCustom = onSelectCustom,
        customTestTag = "settings_color_custom_pill",
        slidersExpanded = customExpanded,
        sliderColorArgb = selectedAccentArgb,
        sliderValueBrightness = 0.85f,
        maxSaturation = 0.96f,
        onSliderColorChanged = onSliderColorChanged,
        hueSliderTestTag = "settings_custom_hue_slider",
        satSliderTestTag = "settings_custom_sat_slider"
    )
}

@Composable
private fun DisplayGlowColorEditor(
    title: String,
    selectedPreset: GlowColorPreset,
    customArgb: Long,
    onSelectPreset: (GlowColorPreset) -> Unit,
    onSelectCustomArgb: (Long) -> Unit,
    testTagPrefix: String
) {
    val isCustom = selectedPreset == GlowColorPreset.CUSTOM
    val primaryColor = MaterialTheme.colorScheme.primary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary
    val activeColor = when (selectedPreset) {
        GlowColorPreset.AUTO -> primaryColor
        GlowColorPreset.CUSTOM -> Color(customArgb.toInt())
        else -> selectedPreset.argb?.let { Color(it.toInt()) } ?: primaryColor
    }
    val secondaryBadgeColor = if (selectedPreset == GlowColorPreset.AUTO) {
        tertiaryColor
    } else {
        activeColor
    }
    val autoLabel = stringResource(R.string.settings_glow_color_auto)
    val badgeText = when (selectedPreset) {
        GlowColorPreset.AUTO -> autoLabel
        GlowColorPreset.CUSTOM -> remember(customArgb) { String.format("#%06X", customArgb and 0xFFFFFFL) }
        else -> remember(selectedPreset) { String.format("#%06X", (selectedPreset.argb ?: 0L) and 0xFFFFFFL) }
    }
    val recommendedPresets = remember {
        GlowColorPreset.entries.filter { it != GlowColorPreset.CUSTOM }
    }
    val recommendedEntries = remember(
        selectedPreset,
        primaryColor,
        tertiaryColor,
        autoLabel,
        testTagPrefix,
        onSelectPreset
    ) {
        val autoGlyph = autoLabel.take(1)
        recommendedPresets.map { preset ->
            val swatchColor = preset.argb?.let { Color(it.toInt()) } ?: primaryColor
            ColorSwatchItem(
                key = preset.name,
                color = swatchColor,
                secondaryGradientColor = if (preset == GlowColorPreset.AUTO) tertiaryColor else null,
                centerGlyph = if (preset == GlowColorPreset.AUTO) autoGlyph else null,
                selected = selectedPreset == preset,
                testTag = "${testTagPrefix}_${preset.name.lowercase()}",
                onClick = { onSelectPreset(preset) }
            )
        }
    }
    val onSelectCustom = remember(onSelectPreset) { { onSelectPreset(GlowColorPreset.CUSTOM) } }

    ExpressiveColorPickerBlock(
        title = title,
        badgeText = badgeText,
        badgePrimaryColor = activeColor,
        badgeSecondaryColor = secondaryBadgeColor,
        recommendedEntries = recommendedEntries,
        customSelected = isCustom,
        onSelectCustom = onSelectCustom,
        customTestTag = "${testTagPrefix}_custom_pill",
        slidersExpanded = isCustom,
        sliderColorArgb = customArgb,
        sliderValueBrightness = 0.92f,
        maxSaturation = 1.0f,
        onSliderColorChanged = onSelectCustomArgb,
        hueSliderTestTag = "${testTagPrefix}_hue_slider",
        satSliderTestTag = "${testTagPrefix}_sat_slider"
    )
}

private data class ColorSwatchItem(
    val key: String,
    val color: Color,
    val secondaryGradientColor: Color? = null,
    val centerGlyph: String? = null,
    val selected: Boolean,
    val testTag: String,
    val onClick: () -> Unit
)

@Composable
private fun ExpressiveColorPickerBlock(
    title: String,
    badgeText: String,
    badgePrimaryColor: Color,
    badgeSecondaryColor: Color,
    recommendedEntries: List<ColorSwatchItem>,
    customSelected: Boolean,
    onSelectCustom: () -> Unit,
    customTestTag: String,
    slidersExpanded: Boolean,
    sliderColorArgb: Long,
    sliderValueBrightness: Float,
    maxSaturation: Float,
    onSliderColorChanged: (Long) -> Unit,
    hueSliderTestTag: String,
    satSliderTestTag: String
) {
    val activeSliderColor = Color(sliderColorArgb.toInt())
    val hsvScratch = remember { FloatArray(3) }
    var lastEmittedArgb by remember { mutableStateOf<Long?>(null) }
    var hue by remember {
        android.graphics.Color.colorToHSV(sliderColorArgb.toInt(), hsvScratch)
        mutableFloatStateOf(hsvScratch[0])
    }
    var saturation by remember {
        android.graphics.Color.colorToHSV(sliderColorArgb.toInt(), hsvScratch)
        mutableFloatStateOf(hsvScratch[1].coerceIn(0.25f, maxSaturation))
    }

    androidx.compose.runtime.LaunchedEffect(sliderColorArgb) {
        if (sliderColorArgb != lastEmittedArgb) {
            android.graphics.Color.colorToHSV(sliderColorArgb.toInt(), hsvScratch)
            hue = hsvScratch[0]
            saturation = hsvScratch[1].coerceIn(0.25f, maxSaturation)
            lastEmittedArgb = sliderColorArgb
        }
    }

    val customInteraction = remember { MutableInteractionSource() }
    val customPressed by customInteraction.collectIsPressedAsState()
    val customPillCornerState = animateDpAsState(
        targetValue = when {
            customPressed -> 9.dp
            customSelected -> 20.dp
            else -> 13.dp
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "custom_color_pill_corner"
    )
    val customPillScaleState = animateFloatAsState(
        targetValue = when {
            customPressed -> 0.94f
            customSelected -> 1.02f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "custom_color_pill_scale"
    )
    val customPillShape = rememberDynamicRoundedShape(customPillCornerState)
    val selectedCustomBg = MaterialTheme.colorScheme.primary
    val selectedCustomFg = if (selectedCustomBg.luminance() > 0.46f) {
        Color(0xFF14161D)
    } else {
        Color.White
    }
    val customPillBgState = animateColorAsState(
        targetValue = if (customSelected) {
            selectedCustomBg
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(180),
        label = "custom_color_pill_bg"
    )
    val customPillFg by animateColorAsState(
        targetValue = if (customSelected) {
            selectedCustomFg
        } else {
            MaterialTheme.colorScheme.onSurface
        },
        animationSpec = tween(180),
        label = "custom_color_pill_fg"
    )
    val customPillBorderColor = if (customSelected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.36f)
    }
    val customPillBorderWidth = if (customSelected) 1.3.dp else 1.dp
    val rainbowSweepBrush = remember {
        Brush.sweepGradient(
            listOf(
                Color.Red,
                Color.Yellow,
                Color.Green,
                Color.Cyan,
                Color.Blue,
                Color.Magenta,
                Color.Red
            )
        )
    }
    val badgeGradientBrush = remember(badgePrimaryColor, badgeSecondaryColor) {
        if (badgePrimaryColor == badgeSecondaryColor) {
            null
        } else {
            Brush.linearGradient(listOf(badgePrimaryColor, badgeSecondaryColor))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .drawBehind {
                                if (badgeGradientBrush != null) {
                                    drawRect(badgeGradientBrush)
                                } else {
                                    drawRect(badgePrimaryColor)
                                }
                            }
                    )
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // Sub-header: Recommended label + Custom expressive toggle pill
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.settings_color_recommended),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .graphicsLayer {
                        val s = customPillScaleState.value
                        scaleX = s
                        scaleY = s
                    }
                    .clip(customPillShape)
                    .drawBehind { drawRect(customPillBgState.value) }
                    .border(customPillBorderWidth, customPillBorderColor, customPillShape)
                    .clickable(
                        interactionSource = customInteraction,
                        indication = androidx.compose.material3.ripple(),
                        onClick = onSelectCustom
                    )
                    .testTag(customTestTag)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .drawBehind {
                                if (customSelected) {
                                    drawRect(activeSliderColor)
                                } else {
                                    drawRect(rainbowSweepBrush)
                                }
                            }
                            .border(
                                width = 1.dp,
                                color = if (customSelected) customPillFg.copy(alpha = 0.45f) else Color.Transparent,
                                shape = CircleShape
                            )
                    )
                    Text(
                        text = stringResource(R.string.settings_color_custom),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = customPillFg
                    )
                }
            }
        }

        // Recommended swatches row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            recommendedEntries.forEach { item ->
                val swatchScaleState = animateFloatAsState(
                    targetValue = if (item.selected) 1.12f else 1f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessMedium
                    ),
                    label = "swatch_scale_${item.key}"
                )
                val gradientBrush = remember(item.color, item.secondaryGradientColor) {
                    item.secondaryGradientColor?.let { second ->
                        Brush.linearGradient(listOf(item.color, second))
                    }
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .graphicsLayer {
                            val s = swatchScaleState.value
                            scaleX = s
                            scaleY = s
                        }
                        .clip(CircleShape)
                        .drawBehind {
                            if (gradientBrush != null) {
                                drawRect(gradientBrush)
                            } else {
                                drawRect(item.color)
                            }
                        }
                        .border(
                            width = if (item.selected) 2.5.dp else 1.dp,
                            color = if (item.selected) {
                                MaterialTheme.colorScheme.onSurface
                            } else {
                                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
                            },
                            shape = CircleShape
                        )
                        .clickable(onClick = item.onClick)
                        .testTag(item.testTag),
                    contentAlignment = Alignment.Center
                ) {
                    if (item.selected) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = if (item.secondaryGradientColor == null && item.color.luminance() > 0.56f) {
                                Color.Black
                            } else {
                                Color.White
                            },
                            modifier = Modifier.size(16.dp)
                        )
                    } else if (item.centerGlyph != null) {
                        Text(
                            text = item.centerGlyph,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = slidersExpanded,
            enter = fadeIn(tween(180)) + expandVertically(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            ),
            exit = fadeOut(tween(140)) + shrinkVertically()
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Custom Hue rainbow slider
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = stringResource(R.string.settings_custom_color_hue),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val hueBrush = remember {
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color.Red,
                                Color.Yellow,
                                Color.Green,
                                Color.Cyan,
                                Color.Blue,
                                Color.Magenta,
                                Color.Red
                            )
                        )
                    }
                    Box(contentAlignment = Alignment.Center) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(CircleShape)
                                .background(hueBrush)
                        )
                        Slider(
                            value = hue,
                            onValueChange = { newHue ->
                                hue = newHue
                                hsvScratch[0] = newHue
                                hsvScratch[1] = saturation
                                hsvScratch[2] = sliderValueBrightness
                                val packed = android.graphics.Color.HSVToColor(hsvScratch)
                                val argb = packed.toLong() and 0xFFFFFFFFL
                                lastEmittedArgb = argb
                                onSliderColorChanged(argb)
                            },
                            valueRange = 0f..360f,
                            colors = SliderDefaults.colors(
                                thumbColor = activeSliderColor,
                                activeTrackColor = Color.Transparent,
                                inactiveTrackColor = Color.Transparent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag(hueSliderTestTag)
                        )
                    }
                }

                // Custom Saturation slider
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = stringResource(R.string.settings_custom_color_saturation),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Box(contentAlignment = Alignment.Center) {
                        val satBrush = remember(hue, sliderValueBrightness, maxSaturation) {
                            hsvScratch[0] = hue
                            hsvScratch[1] = 0.25f
                            hsvScratch[2] = sliderValueBrightness
                            val lowSatColor = Color(android.graphics.Color.HSVToColor(hsvScratch))
                            hsvScratch[1] = maxSaturation
                            val highSatColor = Color(android.graphics.Color.HSVToColor(hsvScratch))
                            Brush.horizontalGradient(listOf(lowSatColor, highSatColor))
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(CircleShape)
                                .background(satBrush)
                        )
                        Slider(
                            value = saturation,
                            onValueChange = { newSat ->
                                saturation = newSat
                                hsvScratch[0] = hue
                                hsvScratch[1] = newSat
                                hsvScratch[2] = sliderValueBrightness
                                val packed = android.graphics.Color.HSVToColor(hsvScratch)
                                val argb = packed.toLong() and 0xFFFFFFFFL
                                lastEmittedArgb = argb
                                onSliderColorChanged(argb)
                            },
                            valueRange = 0.25f..maxSaturation,
                            colors = SliderDefaults.colors(
                                thumbColor = activeSliderColor,
                                activeTrackColor = Color.Transparent,
                                inactiveTrackColor = Color.Transparent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag(satSliderTestTag)
                        )
                    }
                }
            }
        }
    }
}

private enum class GroupedCardPosition {
    SINGLE,
    TOP,
    MIDDLE,
    BOTTOM
}

@Composable
private fun SettingsSectionHeader(
    title: String,
    topSpacing: Dp = 14.dp
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 4.dp, end = 4.dp, top = topSpacing, bottom = 8.dp)
    )
}

@Composable
private fun SettingsGroupedCardSlice(
    position: GroupedCardPosition,
    showTopDivider: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val cardColor = MaterialTheme.colorScheme.surfaceContainer
    val borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f)
    val shape = when (position) {
        GroupedCardPosition.SINGLE -> RoundedCornerShape(22.dp)
        GroupedCardPosition.TOP -> RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)
        GroupedCardPosition.MIDDLE -> RectangleShape
        GroupedCardPosition.BOTTOM -> RoundedCornerShape(bottomStart = 22.dp, bottomEnd = 22.dp)
    }
    val borderPath = remember { Path() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .drawBehind {
                drawRect(cardColor)
                val strokePx = 1.dp.toPx()
                val half = strokePx * 0.5f
                val rPx = 22.dp.toPx()
                val w = size.width
                val h = size.height
                when (position) {
                    GroupedCardPosition.SINGLE -> {
                        drawRoundRect(
                            color = borderColor,
                            topLeft = Offset(half, half),
                            size = Size(w - strokePx, h - strokePx),
                            cornerRadius = CornerRadius((rPx - half).coerceAtLeast(0f)),
                            style = Stroke(width = strokePx)
                        )
                    }
                    GroupedCardPosition.TOP -> {
                        val r = (rPx - half).coerceAtLeast(0f)
                        borderPath.reset()
                        borderPath.moveTo(half, h)
                        borderPath.lineTo(half, r + half)
                        borderPath.arcTo(
                            rect = Rect(half, half, half + 2f * r, half + 2f * r),
                            startAngleDegrees = 180f,
                            sweepAngleDegrees = 90f,
                            forceMoveTo = false
                        )
                        borderPath.lineTo(w - half - r, half)
                        borderPath.arcTo(
                            rect = Rect(w - half - 2f * r, half, w - half, half + 2f * r),
                            startAngleDegrees = 270f,
                            sweepAngleDegrees = 90f,
                            forceMoveTo = false
                        )
                        borderPath.lineTo(w - half, h)
                        drawPath(borderPath, color = borderColor, style = Stroke(width = strokePx))
                    }
                    GroupedCardPosition.MIDDLE -> {
                        drawLine(
                            color = borderColor,
                            start = Offset(half, 0f),
                            end = Offset(half, h),
                            strokeWidth = strokePx
                        )
                        drawLine(
                            color = borderColor,
                            start = Offset(w - half, 0f),
                            end = Offset(w - half, h),
                            strokeWidth = strokePx
                        )
                    }
                    GroupedCardPosition.BOTTOM -> {
                        val r = (rPx - half).coerceAtLeast(0f)
                        borderPath.reset()
                        borderPath.moveTo(half, 0f)
                        borderPath.lineTo(half, h - half - r)
                        borderPath.arcTo(
                            rect = Rect(half, h - half - 2f * r, half + 2f * r, h - half),
                            startAngleDegrees = 180f,
                            sweepAngleDegrees = -90f,
                            forceMoveTo = false
                        )
                        borderPath.lineTo(w - half - r, h - half)
                        borderPath.arcTo(
                            rect = Rect(w - half - 2f * r, h - half - 2f * r, w - half, h - half),
                            startAngleDegrees = 90f,
                            sweepAngleDegrees = -90f,
                            forceMoveTo = false
                        )
                        borderPath.lineTo(w - half, 0f)
                        drawPath(borderPath, color = borderColor, style = Stroke(width = strokePx))
                    }
                }
            }
            .padding(
                top = if (position == GroupedCardPosition.SINGLE || position == GroupedCardPosition.TOP) 4.dp else 0.dp,
                bottom = if (position == GroupedCardPosition.SINGLE || position == GroupedCardPosition.BOTTOM) 4.dp else 0.dp
            )
    ) {
        if (showTopDivider) {
            SettingsCardDivider()
        }
        content()
    }
}

@Composable
private fun rememberDynamicRoundedShape(cornerRadiusState: State<Dp>): Shape {
    return remember(cornerRadiusState) {
        object : Shape {
            override fun createOutline(
                size: Size,
                layoutDirection: LayoutDirection,
                density: Density
            ): Outline {
                val radiusPx = with(density) { cornerRadiusState.value.toPx() }
                    .coerceIn(0f, min(size.width, size.height) * 0.5f)
                return Outline.Rounded(
                    RoundRect(
                        left = 0f,
                        top = 0f,
                        right = size.width,
                        bottom = size.height,
                        cornerRadius = CornerRadius(radiusPx, radiusPx)
                    )
                )
            }
        }
    }
}

@Composable
private fun SettingsCardDivider() {
    HorizontalDivider(
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.22f),
        modifier = Modifier.padding(horizontal = 14.dp)
    )
}

@Composable
private fun SettingsSwitchRow(
    icon: ImageVector?,
    title: String,
    checked: Boolean,
    onToggle: () -> Unit,
    testTag: String,
    isVibrationSwitch: Boolean = false,
    subtitle: String? = null
) {
    val badgeBg by animateColorAsState(
        targetValue = if (checked) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(200),
        label = "switch_badge_bg"
    )
    val badgeTint by animateColorAsState(
        targetValue = if (checked) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = tween(200),
        label = "switch_badge_tint"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clickable(onClick = onToggle)
            .padding(horizontal = 14.dp, vertical = 10.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(badgeBg),
            contentAlignment = Alignment.Center
        ) {
            if (isVibrationSwitch) {
                VibrationStatusIcon(
                    enabled = checked,
                    tint = badgeTint,
                    gapColor = badgeBg,
                    modifier = Modifier.size(19.dp)
                )
            } else if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = badgeTint,
                    modifier = Modifier.size(19.dp)
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!subtitle.isNullOrEmpty()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Switch(
            checked = checked,
            onCheckedChange = { onToggle() }
        )
    }
}

@Composable
private fun SettingsVibrationSection(
    isVibrationEnabled: Boolean,
    vibrationExpanded: Boolean,
    hapticIntensity: HapticIntensity,
    hapticAccentEquals: Boolean,
    onToggleVibration: () -> Unit,
    onToggleVibrationExpanded: () -> Unit,
    onSelectHapticIntensity: (HapticIntensity) -> Unit,
    onToggleHapticAccentEquals: (Boolean) -> Unit,
    onTestHaptic: (CalcSoundType) -> Unit
) {
    val badgeBg by animateColorAsState(
        targetValue = if (isVibrationEnabled) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(200),
        label = "vibration_badge_bg"
    )
    val badgeTint by animateColorAsState(
        targetValue = if (isVibrationEnabled) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = tween(200),
        label = "vibration_badge_tint"
    )
    val intensityLabel = when (hapticIntensity) {
        HapticIntensity.LIGHT -> stringResource(R.string.settings_haptic_light)
        HapticIntensity.MEDIUM -> stringResource(R.string.settings_haptic_medium)
        HapticIntensity.STRONG -> stringResource(R.string.settings_haptic_strong)
    }
    val summaryLabel = if (hapticAccentEquals) {
        stringResource(R.string.settings_haptic_summary_accent, intensityLabel)
    } else {
        intensityLabel
    }
    val expandDescription = stringResource(R.string.settings_haptic_advanced_toggle)

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = onToggleVibration)
                    .padding(vertical = 4.dp)
                    .testTag("settings_vibration_switch"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(badgeBg),
                    contentAlignment = Alignment.Center
                ) {
                    VibrationStatusIcon(
                        enabled = isVibrationEnabled,
                        tint = badgeTint,
                        gapColor = badgeBg,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.feedback_vibration_label),
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    AnimatedVisibility(
                        visible = isVibrationEnabled,
                        enter = fadeIn(tween(180)) + expandVertically(),
                        exit = fadeOut(tween(120)) + shrinkVertically()
                    ) {
                        Text(
                            text = summaryLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            AnimatedVisibility(
                visible = isVibrationEnabled,
                enter = fadeIn(tween(180)) + expandHorizontally(expandFrom = Alignment.End),
                exit = fadeOut(tween(130)) + shrinkHorizontally(shrinkTowards = Alignment.End)
            ) {
                SettingsInlineExpandPill(
                    icon = Icons.Rounded.Tune,
                    expanded = vibrationExpanded,
                    contentDescription = expandDescription,
                    onClick = onToggleVibrationExpanded,
                    testTag = "settings_haptic_advanced_toggle"
                )
            }

            Switch(
                checked = isVibrationEnabled,
                onCheckedChange = { onToggleVibration() }
            )
        }

        AnimatedVisibility(
            visible = isVibrationEnabled && vibrationExpanded,
            enter = fadeIn(tween(180)) + expandVertically(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            ),
            exit = fadeOut(tween(140)) + shrinkVertically()
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.24f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp)
                    .padding(bottom = 12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.settings_haptic_intensity_title),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val lightLabel = stringResource(R.string.settings_haptic_light)
                            val mediumLabel = stringResource(R.string.settings_haptic_medium)
                            val strongLabel = stringResource(R.string.settings_haptic_strong)
                            val hapticOptions = remember(lightLabel, mediumLabel, strongLabel) {
                                listOf(
                                    Triple(HapticIntensity.LIGHT, lightLabel, Icons.Rounded.Vibration),
                                    Triple(HapticIntensity.MEDIUM, mediumLabel, Icons.Rounded.GraphicEq),
                                    Triple(HapticIntensity.STRONG, strongLabel, Icons.Rounded.Bolt)
                                )
                            }
                            hapticOptions.forEach { (intensity, label, icon) ->
                                SettingsChoicePill(
                                    label = label,
                                    icon = icon,
                                    selected = hapticIntensity == intensity,
                                    onClick = remember(onSelectHapticIntensity, intensity) {
                                        { onSelectHapticIntensity(intensity) }
                                    },
                                    modifier = Modifier.weight(1f),
                                    testTag = "settings_haptic_${intensity.name.lowercase()}"
                                )
                            }
                        }
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.22f)
                    )

                    val toggleAccentEquals = remember(onToggleHapticAccentEquals, hapticAccentEquals) {
                        { onToggleHapticAccentEquals(!hapticAccentEquals) }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(onClick = toggleAccentEquals)
                            .padding(vertical = 2.dp)
                            .testTag("settings_haptic_accent_equals_row"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                            Text(
                                text = stringResource(R.string.settings_haptic_accent_equals_title),
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stringResource(R.string.settings_haptic_accent_equals_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = hapticAccentEquals,
                            onCheckedChange = onToggleHapticAccentEquals
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SettingsChoicePill(
                            label = stringResource(R.string.settings_haptic_test_digit),
                            icon = Icons.Rounded.TouchApp,
                            selected = false,
                            onClick = remember(onTestHaptic) { { onTestHaptic(CalcSoundType.DIGIT) } },
                            modifier = Modifier.weight(1f),
                            testTag = "settings_haptic_test_digit_button"
                        )
                        SettingsChoicePill(
                            label = stringResource(R.string.settings_haptic_test_equals),
                            icon = Icons.Rounded.Bolt,
                            selected = false,
                            onClick = remember(onTestHaptic) { { onTestHaptic(CalcSoundType.EQUALS) } },
                            modifier = Modifier.weight(1f),
                            testTag = "settings_haptic_test_equals_button"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsInlineExpandPill(
    icon: ImageVector,
    expanded: Boolean,
    contentDescription: String,
    onClick: () -> Unit,
    testTag: String
) {
    val expandInteraction = remember { MutableInteractionSource() }
    val isExpandPressed by expandInteraction.collectIsPressedAsState()
    val pillCornerState = animateDpAsState(
        targetValue = when {
            isExpandPressed -> 10.dp
            expanded -> 18.dp
            else -> 12.dp
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "inline_expand_pill_corner"
    )
    val pillScaleState = animateFloatAsState(
        targetValue = if (isExpandPressed) 0.92f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "inline_expand_pill_scale"
    )
    val chevronRotationState = animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "inline_expand_chevron"
    )
    val pillBgState = animateColorAsState(
        targetValue = if (expanded) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(180),
        label = "inline_expand_pill_bg"
    )
    val pillFg by animateColorAsState(
        targetValue = if (expanded) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.primary
        },
        animationSpec = tween(180),
        label = "inline_expand_pill_fg"
    )
    val pillShape = rememberDynamicRoundedShape(pillCornerState)
    val pillBorderWidth = if (expanded) 1.2.dp else 1.dp
    val pillBorderColor = if (expanded) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
    } else {
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.32f)
    }

    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag(testTag)
            .semantics { this.contentDescription = contentDescription }
            .clickable(
                interactionSource = expandInteraction,
                indication = androidx.compose.material3.ripple(bounded = false, radius = 24.dp),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .height(34.dp)
                .graphicsLayer {
                    val s = pillScaleState.value
                    scaleX = s
                    scaleY = s
                }
                .clip(pillShape)
                .drawBehind { drawRect(pillBgState.value) }
                .border(pillBorderWidth, pillBorderColor, pillShape)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = pillFg,
                    modifier = Modifier.size(15.dp)
                )
                Icon(
                    imageVector = Icons.Rounded.KeyboardArrowDown,
                    contentDescription = null,
                    tint = pillFg,
                    modifier = Modifier
                        .size(17.dp)
                        .graphicsLayer { rotationZ = chevronRotationState.value }
                )
            }
        }
    }
}

@Composable
private fun SettingsLanguageSection(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val chevronRotationState = animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "language_expand_chevron"
    )
    val systemLabel = stringResource(R.string.settings_language_system)
    val ukrainianLabel = stringResource(R.string.settings_language_ukrainian)
    val englishLabel = stringResource(R.string.settings_language_english)
    val selectedLabel = when (selectedLanguage) {
        AppLanguage.SYSTEM -> systemLabel
        AppLanguage.UKRAINIAN -> ukrainianLabel
        AppLanguage.ENGLISH -> englishLabel
    }
    val selectedCode = when (selectedLanguage) {
        AppLanguage.SYSTEM -> "AUTO"
        AppLanguage.UKRAINIAN -> "УКР"
        AppLanguage.ENGLISH -> "ENG"
    }
    val toggleExpand = remember { { expanded = !expanded } }

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clickable(onClick = toggleExpand)
                    .padding(horizontal = 14.dp, vertical = 9.dp)
                    .testTag("settings_language_toggle"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Translate,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.settings_section_language),
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = selectedLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = if (expanded) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHighest
                    },
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (expanded) {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                        } else {
                            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.34f)
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = selectedCode,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.4.sp
                            ),
                            color = if (expanded) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = null,
                            tint = if (expanded) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier
                                .size(16.dp)
                                .graphicsLayer { rotationZ = chevronRotationState.value }
                        )
                    }
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(tween(180)) + expandVertically(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    )
                ),
                exit = fadeOut(tween(130)) + shrinkVertically()
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.24f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, end = 12.dp, bottom = 10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val languageOptions = remember(systemLabel, ukrainianLabel, englishLabel) {
                            listOf(
                                Triple(AppLanguage.SYSTEM, systemLabel, Icons.Rounded.PhoneAndroid),
                                Triple(AppLanguage.UKRAINIAN, ukrainianLabel, Icons.Rounded.Translate),
                                Triple(AppLanguage.ENGLISH, englishLabel, Icons.Rounded.Language)
                            )
                        }
                        languageOptions.forEach { (language, label, icon) ->
                            SettingsChoicePill(
                                label = label,
                                icon = icon,
                                selected = selectedLanguage == language,
                                onClick = remember(onSelectLanguage, language) {
                                    {
                                        expanded = false
                                        onSelectLanguage(language)
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                height = 38.dp,
                                testTag = "settings_language_${language.name.lowercase()}"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsDynamicColorSection(
    useDynamicColor: Boolean,
    dynamicColorExpanded: Boolean,
    dynamicColorSource: DynamicColorSource,
    dynamicColorVibrancy: DynamicColorVibrancy,
    onToggleDynamicColor: () -> Unit,
    onToggleDynamicColorExpanded: () -> Unit,
    onSelectDynamicColorSource: (DynamicColorSource) -> Unit,
    onSelectDynamicColorVibrancy: (DynamicColorVibrancy) -> Unit
) {
    val badgeBg by animateColorAsState(
        targetValue = if (useDynamicColor) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(200),
        label = "dynamic_color_badge_bg"
    )
    val badgeTint by animateColorAsState(
        targetValue = if (useDynamicColor) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = tween(200),
        label = "dynamic_color_badge_tint"
    )
    val sourceLabel = when (dynamicColorSource) {
        DynamicColorSource.PRIMARY -> stringResource(R.string.settings_dynamic_source_primary)
        DynamicColorSource.SECONDARY -> stringResource(R.string.settings_dynamic_source_secondary)
        DynamicColorSource.TERTIARY -> stringResource(R.string.settings_dynamic_source_tertiary)
    }
    val vibrancyLabel = when (dynamicColorVibrancy) {
        DynamicColorVibrancy.NATURAL -> stringResource(R.string.settings_dynamic_vibrancy_natural)
        DynamicColorVibrancy.BALANCED -> stringResource(R.string.settings_dynamic_vibrancy_balanced)
        DynamicColorVibrancy.VIVID -> stringResource(R.string.settings_dynamic_vibrancy_vivid)
    }
    val expandDescription = stringResource(
        if (dynamicColorExpanded) {
            R.string.settings_dynamic_color_hide
        } else {
            R.string.settings_dynamic_color_expand
        }
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = onToggleDynamicColor)
                    .padding(vertical = 4.dp)
                    .testTag("settings_dynamic_color_switch"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(badgeBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ColorLens,
                        contentDescription = null,
                        tint = badgeTint,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.settings_dynamic_color_title),
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (useDynamicColor) {
                            "$sourceLabel · $vibrancyLabel"
                        } else {
                            stringResource(R.string.settings_dynamic_color_subtitle)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = if (useDynamicColor) 1 else 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            AnimatedVisibility(
                visible = useDynamicColor,
                enter = fadeIn(tween(180)) + expandHorizontally(expandFrom = Alignment.End),
                exit = fadeOut(tween(130)) + shrinkHorizontally(shrinkTowards = Alignment.End)
            ) {
                SettingsInlineExpandPill(
                    icon = Icons.Rounded.Palette,
                    expanded = dynamicColorExpanded,
                    contentDescription = expandDescription,
                    onClick = onToggleDynamicColorExpanded,
                    testTag = "settings_dynamic_color_expand_toggle"
                )
            }

            Switch(
                checked = useDynamicColor,
                onCheckedChange = { onToggleDynamicColor() }
            )
        }

        AnimatedVisibility(
            visible = useDynamicColor && dynamicColorExpanded,
            enter = fadeIn(tween(180)) + expandVertically(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            ),
            exit = fadeOut(tween(140)) + shrinkVertically()
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.24f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp)
                    .padding(bottom = 12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = stringResource(R.string.settings_dynamic_source_title),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val primaryLabel = stringResource(R.string.settings_dynamic_source_primary)
                        val secondaryLabel = stringResource(R.string.settings_dynamic_source_secondary)
                        val tertiaryLabel = stringResource(R.string.settings_dynamic_source_tertiary)
                        val sourceOptions = remember(primaryLabel, secondaryLabel, tertiaryLabel) {
                            listOf(
                                Triple(DynamicColorSource.PRIMARY, primaryLabel, Icons.Rounded.Palette),
                                Triple(DynamicColorSource.SECONDARY, secondaryLabel, Icons.Rounded.Tonality),
                                Triple(DynamicColorSource.TERTIARY, tertiaryLabel, Icons.Rounded.Contrast)
                            )
                        }
                        sourceOptions.forEach { (source, label, icon) ->
                            SettingsChoicePill(
                                label = label,
                                icon = icon,
                                selected = dynamicColorSource == source,
                                onClick = remember(onSelectDynamicColorSource, source) {
                                    { onSelectDynamicColorSource(source) }
                                },
                                modifier = Modifier.weight(1f),
                                testTag = "settings_dynamic_source_${source.name.lowercase()}"
                            )
                        }
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.22f)
                    )

                    Text(
                        text = stringResource(R.string.settings_dynamic_vibrancy_title),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val naturalLabel = stringResource(R.string.settings_dynamic_vibrancy_natural)
                        val balancedLabel = stringResource(R.string.settings_dynamic_vibrancy_balanced)
                        val vividLabel = stringResource(R.string.settings_dynamic_vibrancy_vivid)
                        val vibrancyOptions = remember(naturalLabel, balancedLabel, vividLabel) {
                            listOf(
                                Triple(DynamicColorVibrancy.NATURAL, naturalLabel, Icons.Rounded.WaterDrop),
                                Triple(DynamicColorVibrancy.BALANCED, balancedLabel, Icons.Rounded.Tune),
                                Triple(DynamicColorVibrancy.VIVID, vividLabel, Icons.Rounded.AutoAwesome)
                            )
                        }
                        vibrancyOptions.forEach { (vibrancy, label, icon) ->
                            SettingsChoicePill(
                                label = label,
                                icon = icon,
                                selected = dynamicColorVibrancy == vibrancy,
                                onClick = remember(onSelectDynamicColorVibrancy, vibrancy) {
                                    { onSelectDynamicColorVibrancy(vibrancy) }
                                },
                                modifier = Modifier.weight(1f),
                                testTag = "settings_dynamic_vibrancy_${vibrancy.name.lowercase()}"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsChoicePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    height: Dp = 42.dp
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val cornerDpState = animateDpAsState(
        targetValue = when {
            isPressed -> 10.dp
            selected -> 22.dp
            else -> 14.dp
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "choice_pill_corner"
    )
    val scaleState = animateFloatAsState(
        targetValue = when {
            isPressed -> 0.94f
            selected -> 1.015f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "choice_pill_scale"
    )
    val selectedBg = MaterialTheme.colorScheme.primary
    val selectedTextColor = if (selectedBg.luminance() > 0.46f) {
        Color(0xFF14161D)
    } else {
        Color.White
    }
    val containerColorState = animateColorAsState(
        targetValue = if (selected) {
            selectedBg
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(180),
        label = "choice_pill_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            selectedTextColor
        } else {
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
        },
        animationSpec = tween(180),
        label = "choice_pill_fg"
    )
    val shape = rememberDynamicRoundedShape(cornerDpState)
    val borderWidth = if (selected) 1.3.dp else 1.dp
    val borderColor = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.36f)
    }

    Box(
        propagateMinConstraints = true,
        modifier = modifier
            .height(height)
            .minimumInteractiveComponentSize()
            .graphicsLayer {
                val s = scaleState.value
                scaleX = s
                scaleY = s
            }
            .clip(shape)
            .drawBehind { drawRect(containerColorState.value) }
            .border(borderWidth, borderColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                onClick = onClick
            )
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (selected) contentColor else MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                    modifier = Modifier.size(14.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontSize = 11.5.sp,
                    letterSpacing = (-0.1).sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold
                ),
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ExpressiveTouchPreviewStage(
    buttonShapeStyle: ButtonShapeStyle,
    glowColorPreset: GlowColorPreset,
    glowTarget: GlowTarget,
    glowIntensity: Float,
    colorTintDigits: Boolean,
    keyPressEffect: KeyPressEffect,
    expressiveTouchStyle: ExpressiveTouchStyle
) {
    val restingCorner = when (buttonShapeStyle) {
        ButtonShapeStyle.PILL -> 50.dp
        ButtonShapeStyle.SQUIRCLE -> 20.dp
        ButtonShapeStyle.SHARP -> 11.dp
    }
    val pressedCorner = when (buttonShapeStyle) {
        ButtonShapeStyle.PILL -> 14.dp
        ButtonShapeStyle.SQUIRCLE -> 11.dp
        ButtonShapeStyle.SHARP -> 6.dp
    }
    val glowColor = glowColorPreset.argb?.let { Color(it) }
    val noOpClick = remember { {} }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.28f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.settings_expressive_preview_hint),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ExpressiveCalcButton(
                    label = "7",
                    role = CalcButtonRole.DIGIT,
                    testTag = "settings_expressive_preview_digit",
                    onClick = noOpClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    hasGlow = glowTarget == GlowTarget.ALL_KEYS,
                    glowIntensity = glowIntensity,
                    glowColorOverride = glowColor,
                    colorTintEnabled = colorTintDigits,
                    keyPressEffect = keyPressEffect,
                    pressSparksEnabled = true,
                    expressiveTouchStyle = expressiveTouchStyle,
                    restingCornerRadius = restingCorner,
                    pressedCornerRadius = pressedCorner,
                    textStyle = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium)
                )
                ExpressiveCalcButton(
                    label = "=",
                    role = CalcButtonRole.EQUALS,
                    testTag = "settings_expressive_preview_equals",
                    onClick = noOpClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    hasGlow = glowTarget != GlowTarget.OFF,
                    glowIntensity = glowIntensity,
                    glowColorOverride = glowColor,
                    colorTintEnabled = true,
                    keyPressEffect = keyPressEffect,
                    pressSparksEnabled = true,
                    expressiveTouchStyle = expressiveTouchStyle,
                    restingCornerRadius = restingCorner,
                    pressedCornerRadius = pressedCorner,
                    textStyle = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
                )
            }
        }
    }
}

@Composable
private fun ResultAnimOptionTile(
    style: ResultAnimStyle,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val containerColorState = animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(180),
        label = "result_anim_tile_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
        },
        animationSpec = tween(180),
        label = "result_anim_tile_fg"
    )
    val scaleState = animateFloatAsState(
        targetValue = when {
            isPressed -> 0.94f
            selected -> 1.02f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "result_anim_tile_scale"
    )
    val cornerDpState = animateDpAsState(
        targetValue = when {
            isPressed -> 10.dp
            selected -> 22.dp
            else -> 14.dp
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "result_anim_tile_corner"
    )
    val shape = rememberDynamicRoundedShape(cornerDpState)
    val primaryTint = if (selected) MaterialTheme.colorScheme.primary else contentColor
    val secondaryTint = if (selected) MaterialTheme.colorScheme.tertiary else contentColor.copy(alpha = 0.68f)
    val motionPath = remember { Path() }
    val borderWidth = if (selected) 1.5.dp else 1.dp
    val borderColor = if (selected) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
    } else {
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.34f)
    }

    Box(
        propagateMinConstraints = true,
        modifier = modifier
            .height(64.dp)
            .minimumInteractiveComponentSize()
            .graphicsLayer {
                val s = scaleState.value
                scaleX = s
                scaleY = s
            }
            .clip(shape)
            .drawBehind { drawRect(containerColorState.value) }
            .border(borderWidth, borderColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                onClick = onClick
            )
            .testTag(testTag)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterVertically)
        ) {
            Canvas(modifier = Modifier.size(22.dp)) {
                val cx = size.width * 0.5f
                val cy = size.height * 0.5f
                val r = size.minDimension * 0.42f
                when (style) {
                    ResultAnimStyle.SLIDE_UP -> {
                        val sw = 1.7.dp.toPx()
                        // Trailing baseline bars fading upward
                        drawLine(
                            color = secondaryTint.copy(alpha = 0.42f),
                            start = Offset(cx - r * 0.72f, cy + r * 0.72f),
                            end = Offset(cx + r * 0.72f, cy + r * 0.72f),
                            strokeWidth = sw * 0.9f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = secondaryTint.copy(alpha = 0.72f),
                            start = Offset(cx - r * 0.56f, cy + r * 0.25f),
                            end = Offset(cx + r * 0.56f, cy + r * 0.25f),
                            strokeWidth = sw,
                            cap = StrokeCap.Round
                        )
                        // Upward chevron
                        motionPath.reset()
                        motionPath.moveTo(cx - r * 0.58f, cy - r * 0.14f)
                        motionPath.lineTo(cx, cy - r * 0.72f)
                        motionPath.lineTo(cx + r * 0.58f, cy - r * 0.14f)
                        drawPath(
                            path = motionPath,
                            color = primaryTint,
                            style = Stroke(width = sw * 1.1f, cap = StrokeCap.Round)
                        )
                    }
                    ResultAnimStyle.ELASTIC_POP -> {
                        drawRoundRect(
                            color = primaryTint.copy(alpha = 0.22f),
                            topLeft = Offset(cx - r * 0.62f, cy - r * 0.48f),
                            size = Size(r * 1.24f, r * 0.96f),
                            cornerRadius = CornerRadius(r * 0.34f, r * 0.34f)
                        )
                        drawRoundRect(
                            color = primaryTint,
                            topLeft = Offset(cx - r * 0.62f, cy - r * 0.48f),
                            size = Size(r * 1.24f, r * 0.96f),
                            cornerRadius = CornerRadius(r * 0.34f, r * 0.34f),
                            style = Stroke(width = 1.6.dp.toPx())
                        )
                        val tickInner = r * 0.88f
                        val tickOuter = r * 1.15f
                        for (i in 0 until 4) {
                            val angle = (45f + i * 90f) * (PI.toFloat() / 180f)
                            val ca = cos(angle)
                            val sa = sin(angle)
                            drawLine(
                                color = secondaryTint,
                                start = Offset(cx + ca * tickInner, cy + sa * tickInner),
                                end = Offset(cx + ca * tickOuter, cy + sa * tickOuter),
                                strokeWidth = 1.6.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }
                    }
                    ResultAnimStyle.SHIMMER_SWEEP -> {
                        drawRoundRect(
                            color = primaryTint.copy(alpha = 0.18f),
                            topLeft = Offset(cx - r * 0.92f, cy - r * 0.56f),
                            size = Size(r * 1.84f, r * 1.12f),
                            cornerRadius = CornerRadius(r * 0.42f, r * 0.42f)
                        )
                        drawRoundRect(
                            color = primaryTint,
                            topLeft = Offset(cx - r * 0.92f, cy - r * 0.56f),
                            size = Size(r * 1.84f, r * 1.12f),
                            cornerRadius = CornerRadius(r * 0.42f, r * 0.42f),
                            style = Stroke(width = 1.5.dp.toPx())
                        )
                        drawLine(
                            color = secondaryTint.copy(alpha = 0.45f),
                            start = Offset(cx - r * 0.48f, cy + r * 0.42f),
                            end = Offset(cx + r * 0.48f, cy - r * 0.42f),
                            strokeWidth = 3.6.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = secondaryTint,
                            start = Offset(cx - r * 0.48f, cy + r * 0.42f),
                            end = Offset(cx + r * 0.48f, cy - r * 0.42f),
                            strokeWidth = 1.6.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                    ResultAnimStyle.ZOOM_FOCUS -> {
                        val sw = 1.6.dp.toPx()
                        val b = r * 0.96f
                        val leg = r * 0.44f
                        // Four corner focus viewfinder brackets closing inward
                        motionPath.reset()
                        // Top-left
                        motionPath.moveTo(cx - b, cy - b + leg)
                        motionPath.lineTo(cx - b, cy - b)
                        motionPath.lineTo(cx - b + leg, cy - b)
                        // Top-right
                        motionPath.moveTo(cx + b - leg, cy - b)
                        motionPath.lineTo(cx + b, cy - b)
                        motionPath.lineTo(cx + b, cy - b + leg)
                        // Bottom-right
                        motionPath.moveTo(cx + b, cy + b - leg)
                        motionPath.lineTo(cx + b, cy + b)
                        motionPath.lineTo(cx + b - leg, cy + b)
                        // Bottom-left
                        motionPath.moveTo(cx - b + leg, cy + b)
                        motionPath.lineTo(cx - b, cy + b)
                        motionPath.lineTo(cx - b, cy + b - leg)
                        drawPath(
                            path = motionPath,
                            color = primaryTint,
                            style = Stroke(width = sw, cap = StrokeCap.Round)
                        )
                        drawCircle(
                            color = secondaryTint.copy(alpha = 0.28f),
                            radius = r * 0.50f,
                            center = Offset(cx, cy)
                        )
                        drawCircle(
                            color = primaryTint,
                            radius = r * 0.24f,
                            center = Offset(cx, cy)
                        )
                    }
                    ResultAnimStyle.GLIDE_RIGHT -> {
                        val sw = 1.7.dp.toPx()
                        // Speed trail lines from right
                        drawLine(
                            color = secondaryTint.copy(alpha = 0.45f),
                            start = Offset(cx + r * 0.94f, cy - r * 0.45f),
                            end = Offset(cx + r * 0.25f, cy - r * 0.45f),
                            strokeWidth = sw * 0.9f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = secondaryTint.copy(alpha = 0.72f),
                            start = Offset(cx + r * 0.94f, cy + r * 0.45f),
                            end = Offset(cx + r * 0.12f, cy + r * 0.45f),
                            strokeWidth = sw * 0.9f,
                            cap = StrokeCap.Round
                        )
                        // Center glide arrow pointing left
                        drawLine(
                            color = primaryTint,
                            start = Offset(cx + r * 0.78f, cy),
                            end = Offset(cx - r * 0.72f, cy),
                            strokeWidth = sw,
                            cap = StrokeCap.Round
                        )
                        motionPath.reset()
                        motionPath.moveTo(cx - r * 0.22f, cy - r * 0.48f)
                        motionPath.lineTo(cx - r * 0.76f, cy)
                        motionPath.lineTo(cx - r * 0.22f, cy + r * 0.48f)
                        drawPath(
                            path = motionPath,
                            color = primaryTint,
                            style = Stroke(width = sw * 1.05f, cap = StrokeCap.Round)
                        )
                    }
                    ResultAnimStyle.FLIP_REVEAL -> {
                        // Split-flap flip card with center hinge line
                        drawRoundRect(
                            color = primaryTint.copy(alpha = 0.20f),
                            topLeft = Offset(cx - r * 0.88f, cy - r * 0.78f),
                            size = Size(r * 1.76f, r * 1.56f),
                            cornerRadius = CornerRadius(r * 0.34f, r * 0.34f)
                        )
                        drawRoundRect(
                            color = primaryTint,
                            topLeft = Offset(cx - r * 0.88f, cy - r * 0.78f),
                            size = Size(r * 1.76f, r * 1.56f),
                            cornerRadius = CornerRadius(r * 0.34f, r * 0.34f),
                            style = Stroke(width = 1.5.dp.toPx())
                        )
                        // Horizontal split-flap hinge
                        drawLine(
                            color = secondaryTint,
                            start = Offset(cx - r * 0.88f, cy),
                            end = Offset(cx + r * 0.88f, cy),
                            strokeWidth = 1.5.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        // Curved flip arrow indicator on top half
                        drawCircle(
                            color = primaryTint.copy(alpha = 0.85f),
                            radius = r * 0.16f,
                            center = Offset(cx - r * 0.45f, cy - r * 0.36f)
                        )
                        drawCircle(
                            color = secondaryTint.copy(alpha = 0.90f),
                            radius = r * 0.16f,
                            center = Offset(cx + r * 0.45f, cy + r * 0.36f)
                        )
                    }
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontSize = 11.5.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold
                ),
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ResultAnimPreviewStage(
    style: ResultAnimStyle
) {
    val samples = remember {
        listOf(
            "24 × 7" to "168",
            "15²" to "225",
            "84 ÷ 2" to "42",
            "12 × 9" to "108"
        )
    }
    var sampleIndex by remember { mutableIntStateOf(0) }
    var playTrigger by remember { mutableIntStateOf(0) }

    val revealAnim = remember { Animatable(1f) }
    val shimmerAnim = remember { Animatable(0f) }

    LaunchedEffect(style, playTrigger) {
        when (style) {
            ResultAnimStyle.SLIDE_UP -> {
                shimmerAnim.snapTo(0f)
                revealAnim.snapTo(0f)
                revealAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 200, easing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f))
                )
            }
            ResultAnimStyle.ELASTIC_POP -> {
                shimmerAnim.snapTo(0f)
                revealAnim.snapTo(0f)
                revealAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = spring(
                        dampingRatio = 0.46f,
                        stiffness = 520f
                    )
                )
            }
            ResultAnimStyle.SHIMMER_SWEEP -> {
                revealAnim.snapTo(0f)
                launch {
                    revealAnim.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(durationMillis = 160, easing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f))
                    )
                }
                launch {
                    shimmerAnim.snapTo(0f)
                    shimmerAnim.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(durationMillis = 780, easing = CubicBezierEasing(0.22f, 0.82f, 0.28f, 1f))
                    )
                    shimmerAnim.snapTo(0f)
                }
            }
            ResultAnimStyle.ZOOM_FOCUS -> {
                shimmerAnim.snapTo(0f)
                revealAnim.snapTo(0f)
                revealAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = spring(
                        dampingRatio = 0.68f,
                        stiffness = 480f
                    )
                )
            }
            ResultAnimStyle.GLIDE_RIGHT -> {
                shimmerAnim.snapTo(0f)
                revealAnim.snapTo(0f)
                revealAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = spring(
                        dampingRatio = 0.78f,
                        stiffness = 500f
                    )
                )
            }
            ResultAnimStyle.FLIP_REVEAL -> {
                shimmerAnim.snapTo(0f)
                revealAnim.snapTo(0f)
                revealAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = spring(
                        dampingRatio = 0.66f,
                        stiffness = 440f
                    )
                )
            }
        }
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val stageCornerState = animateDpAsState(
        targetValue = if (isPressed) 14.dp else 18.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "result_preview_corner"
    )
    val stageScaleState = animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "result_preview_scale"
    )
    val stageShape = rememberDynamicRoundedShape(stageCornerState)
    val stageContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest
    val stageBorderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.28f)
    val (expr, res) = samples[sampleIndex % samples.size]
    val shimmerPrimary = MaterialTheme.colorScheme.primary
    val shimmerTertiary = MaterialTheme.colorScheme.tertiary
    val shimmerUnderColors = remember(shimmerPrimary, shimmerTertiary) {
        listOf(
            Color.Transparent,
            shimmerPrimary.copy(alpha = 0.28f),
            shimmerTertiary.copy(alpha = 0.24f),
            Color.Transparent
        )
    }
    val shimmerOverColors = remember(shimmerTertiary) {
        listOf(
            Color.Transparent,
            shimmerTertiary.copy(alpha = 0.95f),
            Color.White.copy(alpha = 0.96f),
            shimmerTertiary.copy(alpha = 0.95f),
            Color.Transparent
        )
    }

    Box(
        propagateMinConstraints = true,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                val s = stageScaleState.value
                scaleX = s
                scaleY = s
            }
            .clip(stageShape)
            .drawBehind { drawRect(stageContainerColor) }
            .border(1.dp, stageBorderColor, stageShape)
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple()
            ) {
                sampleIndex = (sampleIndex + 1) % samples.size
                playTrigger += 1
            }
            .testTag("settings_result_anim_preview_stage")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    text = stringResource(R.string.settings_result_anim_preview_hint),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(1.dp)
            ) {
                Text(
                    text = expr,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                    maxLines = 1
                )
                Text(
                    text = res,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .graphicsLayer {
                            val p = revealAnim.value
                            if (p != 1f) {
                                alpha = (0.12f + 0.88f * p).coerceIn(0f, 1f)
                                when (style) {
                                    ResultAnimStyle.SLIDE_UP -> {
                                        translationY = (1f - p) * 18.dp.toPx()
                                    }
                                    ResultAnimStyle.ELASTIC_POP -> {
                                        val s = 0.72f + 0.28f * p
                                        scaleX = s
                                        scaleY = s
                                        transformOrigin = TransformOrigin(1f, 0.5f)
                                        translationY = (1f - p) * 6.dp.toPx()
                                    }
                                    ResultAnimStyle.SHIMMER_SWEEP -> {
                                        val s = 0.94f + 0.06f * p
                                        scaleX = s
                                        scaleY = s
                                        transformOrigin = TransformOrigin(1f, 0.5f)
                                    }
                                    ResultAnimStyle.ZOOM_FOCUS -> {
                                        val s = 1.24f - 0.24f * p
                                        scaleX = s
                                        scaleY = s
                                        transformOrigin = TransformOrigin(1f, 0.5f)
                                    }
                                    ResultAnimStyle.GLIDE_RIGHT -> {
                                        translationX = (1f - p) * 34.dp.toPx()
                                    }
                                    ResultAnimStyle.FLIP_REVEAL -> {
                                        rotationX = (1f - p) * -72f
                                        cameraDistance = 12f * density
                                        transformOrigin = TransformOrigin(0.5f, 0.5f)
                                    }
                                }
                            }
                            if (style == ResultAnimStyle.SHIMMER_SWEEP && shimmerAnim.value in 0.001f..0.999f) {
                                compositingStrategy = CompositingStrategy.Offscreen
                            }
                        }
                        .drawWithContent {
                            val sh = shimmerAnim.value
                            val isGleaming = style == ResultAnimStyle.SHIMMER_SWEEP && sh > 0.001f && sh < 0.999f
                            if (isGleaming) {
                                val bandW = (size.width * 0.58f).coerceAtLeast(44.dp.toPx())
                                val startX = -bandW + (size.width + bandW * 2f) * sh
                                drawRoundRect(
                                    brush = Brush.linearGradient(
                                        colors = shimmerUnderColors,
                                        start = Offset(startX, 0f),
                                        end = Offset(startX + bandW, size.height)
                                    ),
                                    cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
                                )
                            }
                            drawContent()
                            if (isGleaming) {
                                val bandW = (size.width * 0.56f).coerceAtLeast(42.dp.toPx())
                                val startX = -bandW + (size.width + bandW * 2f) * sh
                                drawRect(
                                    brush = Brush.linearGradient(
                                        colors = shimmerOverColors,
                                        start = Offset(startX, 0f),
                                        end = Offset(startX + bandW, size.height)
                                    ),
                                    blendMode = BlendMode.SrcAtop
                                )
                            }
                        }
                )
            }
        }
    }
}

@Composable
private fun ExpressiveEffectOptionTile(
    style: ExpressiveTouchStyle,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val containerColorState = animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
        animationSpec = tween(180),
        label = "expressive_tile_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
        },
        animationSpec = tween(180),
        label = "expressive_tile_fg"
    )
    val scaleState = animateFloatAsState(
        targetValue = when {
            isPressed -> 0.94f
            selected -> 1.02f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "expressive_tile_scale"
    )
    val cornerDpState = animateDpAsState(
        targetValue = when {
            isPressed -> 10.dp
            selected -> 22.dp
            else -> 14.dp
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "expressive_tile_corner"
    )
    val shape = rememberDynamicRoundedShape(cornerDpState)
    val primaryTint = if (selected) MaterialTheme.colorScheme.primary else contentColor
    val secondaryTint = if (selected) MaterialTheme.colorScheme.tertiary else contentColor.copy(alpha = 0.72f)
    val iconPath = remember { Path() }
    val borderWidth = if (selected) 1.5.dp else 1.dp
    val borderColor = if (selected) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
    } else {
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.34f)
    }

    Box(
        propagateMinConstraints = true,
        modifier = modifier
            .height(60.dp)
            .minimumInteractiveComponentSize()
            .graphicsLayer {
                val s = scaleState.value
                scaleX = s
                scaleY = s
            }
            .clip(shape)
            .drawBehind { drawRect(containerColorState.value) }
            .border(borderWidth, borderColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                onClick = onClick
            )
            .testTag(testTag)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically)
        ) {
            Canvas(modifier = Modifier.size(20.dp)) {
                val cx = size.width * 0.5f
                val cy = size.height * 0.5f
                val r = size.minDimension * 0.40f
                when (style) {
                    ExpressiveTouchStyle.TONAL_HALO -> {
                        drawRoundRect(
                            color = secondaryTint.copy(alpha = 0.16f),
                            topLeft = Offset(cx - r * 1.26f, cy - r * 0.96f),
                            size = Size(r * 2.52f, r * 1.92f),
                            cornerRadius = CornerRadius(r * 0.64f, r * 0.64f)
                        )
                        drawRoundRect(
                            color = secondaryTint.copy(alpha = 0.68f),
                            topLeft = Offset(cx - r * 1.26f, cy - r * 0.96f),
                            size = Size(r * 2.52f, r * 1.92f),
                            cornerRadius = CornerRadius(r * 0.64f, r * 0.64f),
                            style = Stroke(width = 1.2.dp.toPx())
                        )
                        drawRoundRect(
                            color = primaryTint.copy(alpha = 0.22f),
                            topLeft = Offset(cx - r * 0.90f, cy - r * 0.64f),
                            size = Size(r * 1.80f, r * 1.28f),
                            cornerRadius = CornerRadius(r * 0.42f, r * 0.42f)
                        )
                        drawRoundRect(
                            color = primaryTint,
                            topLeft = Offset(cx - r * 0.90f, cy - r * 0.64f),
                            size = Size(r * 1.80f, r * 1.28f),
                            cornerRadius = CornerRadius(r * 0.42f, r * 0.42f),
                            style = Stroke(width = 1.6.dp.toPx())
                        )
                    }
                    ExpressiveTouchStyle.FLOWER_MORPH -> {
                        iconPath.reset()
                        val pts = 32
                        for (i in 0 until pts) {
                            val theta = (i.toFloat() / pts.toFloat()) * (2f * PI.toFloat())
                            val rad = r * (0.94f + 0.14f * cos(8f * theta))
                            val px = cx + rad * cos(theta)
                            val py = cy + rad * sin(theta)
                            if (i == 0) iconPath.moveTo(px, py) else iconPath.lineTo(px, py)
                        }
                        iconPath.close()
                        drawPath(iconPath, color = primaryTint.copy(alpha = 0.24f))
                        drawPath(iconPath, color = primaryTint, style = Stroke(width = 1.5.dp.toPx()))
                        drawCircle(color = secondaryTint.copy(alpha = 0.85f), radius = r * 0.24f, center = Offset(cx, cy))
                    }
                    ExpressiveTouchStyle.SPRING_WAVE -> {
                        drawCircle(color = primaryTint.copy(alpha = 0.16f), radius = r * 1.04f, center = Offset(cx, cy))
                        drawCircle(
                            color = secondaryTint.copy(alpha = 0.72f),
                            radius = r * 1.04f,
                            center = Offset(cx, cy),
                            style = Stroke(width = 1.2.dp.toPx())
                        )
                        drawCircle(
                            color = primaryTint,
                            radius = r * 0.64f,
                            center = Offset(cx, cy),
                            style = Stroke(width = 1.6.dp.toPx())
                        )
                        drawCircle(color = primaryTint, radius = r * 0.24f, center = Offset(cx, cy))
                    }
                    ExpressiveTouchStyle.CAPSULE_BURST -> {
                        val sw = 2.5.dp.toPx()
                        val inner = r * 0.44f
                        val outer = r * 1.06f
                        for (i in 0 until 6) {
                            val a = (i * 60f) * (PI.toFloat() / 180f)
                            val ca = cos(a)
                            val sa = sin(a)
                            val col = if (i % 2 == 0) primaryTint else secondaryTint
                            drawLine(
                                color = col.copy(alpha = 0.28f),
                                start = Offset(cx + ca * inner, cy + sa * inner),
                                end = Offset(cx + ca * outer, cy + sa * outer),
                                strokeWidth = sw * 1.45f,
                                cap = StrokeCap.Round
                            )
                            drawLine(
                                color = col,
                                start = Offset(cx + ca * inner, cy + sa * inner),
                                end = Offset(cx + ca * outer, cy + sa * outer),
                                strokeWidth = sw,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                    ExpressiveTouchStyle.CLOVER_BLOOM -> {
                        iconPath.reset()
                        val pts = 32
                        for (i in 0 until pts) {
                            val theta = (i.toFloat() / pts.toFloat()) * (2f * PI.toFloat())
                            val rad = r * (0.78f + 0.26f * cos(4f * theta))
                            val px = cx + rad * cos(theta)
                            val py = cy + rad * sin(theta)
                            if (i == 0) iconPath.moveTo(px, py) else iconPath.lineTo(px, py)
                        }
                        iconPath.close()
                        drawPath(iconPath, color = primaryTint.copy(alpha = 0.25f))
                        drawPath(iconPath, color = primaryTint, style = Stroke(width = 1.5.dp.toPx()))
                        drawCircle(color = secondaryTint, radius = r * 0.24f, center = Offset(cx, cy))
                    }
                    ExpressiveTouchStyle.PRISM_SHIMMER -> {
                        drawRoundRect(
                            color = primaryTint.copy(alpha = 0.18f),
                            topLeft = Offset(cx - r, cy - r * 0.78f),
                            size = Size(r * 2f, r * 1.56f),
                            cornerRadius = CornerRadius(r * 0.42f, r * 0.42f)
                        )
                        drawRoundRect(
                            color = primaryTint,
                            topLeft = Offset(cx - r, cy - r * 0.78f),
                            size = Size(r * 2f, r * 1.56f),
                            cornerRadius = CornerRadius(r * 0.42f, r * 0.42f),
                            style = Stroke(width = 1.5.dp.toPx())
                        )
                        drawLine(
                            color = secondaryTint.copy(alpha = 0.45f),
                            start = Offset(cx - r * 0.56f, cy + r * 0.54f),
                            end = Offset(cx + r * 0.56f, cy - r * 0.54f),
                            strokeWidth = 3.2.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = secondaryTint,
                            start = Offset(cx - r * 0.56f, cy + r * 0.54f),
                            end = Offset(cx + r * 0.56f, cy - r * 0.54f),
                            strokeWidth = 1.5.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                ),
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SettingsScaleSliderRow(
    icon: ImageVector,
    title: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
    testTag: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    text = "${(value * 100f).roundToInt()}%",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag)
        )
    }
}

