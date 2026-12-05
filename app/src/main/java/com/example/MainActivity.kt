package com.example

import android.content.Context
import android.content.ContextWrapper
import android.content.res.AssetManager
import android.content.res.Configuration
import android.content.res.Resources
import android.hardware.display.DisplayManager
import android.os.Build
import android.os.Bundle
import android.os.LocaleList
import android.view.Display
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ai.configureAppCheck
import com.example.data.preferences.AppLanguage
import com.example.data.preferences.UserPreferencesRepository
import com.example.ui.CalculatorViewModel
import com.example.ui.components.LanguageSwitchOverlayDialog
import com.example.ui.screens.CalculatorScreen
import com.example.ui.theme.AppLocaleResources
import com.example.ui.theme.ExpressiveBackgroundDark
import com.example.ui.theme.ExpressiveBackgroundLight
import com.example.ui.theme.ExpressiveCalcTheme
import com.example.ui.theme.LocalAppLocaleConfig
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : ComponentActivity() {

    private var displayManager: DisplayManager? = null
    private val displayListener = object : DisplayManager.DisplayListener {
        override fun onDisplayAdded(displayId: Int) = applyHighestSupportedRefreshRate()
        override fun onDisplayRemoved(displayId: Int) = Unit
        override fun onDisplayChanged(displayId: Int) = applyHighestSupportedRefreshRate()
    }

    override fun attachBaseContext(newBase: Context) {
        val initialLanguage = runCatching {
            UserPreferencesRepository(newBase).readInitialPreferencesSync().appLanguage
        }.getOrDefault(AppLanguage.SYSTEM)

        if (initialLanguage == AppLanguage.SYSTEM) {
            super.attachBaseContext(newBase)
            return
        }

        val targetLocale = resolveTargetLocale(
            appLanguage = initialLanguage,
            systemLocales = Resources.getSystem().configuration.locales
        )
        Locale.setDefault(targetLocale)
        val config = Configuration(newBase.resources.configuration).apply {
            setLocale(targetLocale)
            setLayoutDirection(targetLocale)
        }
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)

        val initialPrefs = UserPreferencesRepository(applicationContext).readInitialPreferencesSync()
        val initialDark = initialPrefs.themeMode == ThemeMode.DARK

        window.setBackgroundDrawable(
            (if (initialDark) ExpressiveBackgroundDark else ExpressiveBackgroundLight)
                .toArgb()
                .toDrawable()
        )

        val barStyle = if (initialDark) {
            SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        } else {
            SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        }
        enableEdgeToEdge(statusBarStyle = barStyle, navigationBarStyle = barStyle)
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = !initialDark
            isAppearanceLightNavigationBars = !initialDark
        }

        displayManager = getSystemService(Context.DISPLAY_SERVICE) as? DisplayManager
        displayManager?.registerDisplayListener(displayListener, null)

        setContent {
            val calculatorViewModel: CalculatorViewModel = viewModel()
            val rootConfig by calculatorViewModel.appRootConfig.collectAsStateWithLifecycle()
            val activityScope = rememberCoroutineScope()

            var switchingTargetLanguage by remember { mutableStateOf<AppLanguage?>(null) }
            var isLanguageReady by remember { mutableStateOf(false) }
            var isLanguageExiting by remember { mutableStateOf(false) }
            var localeReloadEpoch by remember { mutableIntStateOf(0) }
            var languageSwitchJob by remember { mutableStateOf<Job?>(null) }
            val languageOverlayProgress = remember { Animatable(0f) }

            val requestAppLanguageChange: (AppLanguage) -> Unit = remember(calculatorViewModel, activityScope) {
                { newLanguage ->
                    val currentLanguage = calculatorViewModel.appRootConfig.value.appLanguage
                    if (newLanguage != currentLanguage && switchingTargetLanguage != newLanguage) {
                        languageSwitchJob?.cancel()
                        languageSwitchJob = activityScope.launch {
                            try {
                                switchingTargetLanguage = newLanguage
                                isLanguageReady = false
                                isLanguageExiting = false
                                languageOverlayProgress.snapTo(0f)
                                languageOverlayProgress.animateTo(
                                    targetValue = 1f,
                                    animationSpec = tween(
                                        durationMillis = 200,
                                        easing = FastOutSlowInEasing
                                    )
                                )
                                calculatorViewModel.setAppLanguage(newLanguage)
                                localeReloadEpoch += 1
                                withFrameNanos { }
                                withFrameNanos { }
                                delay(200L)
                                isLanguageReady = true
                                delay(210L)
                                isLanguageExiting = true
                                languageOverlayProgress.animateTo(
                                    targetValue = 0f,
                                    animationSpec = tween(
                                        durationMillis = 240,
                                        easing = CubicBezierEasing(0.2f, 0.9f, 0.3f, 1f)
                                    )
                                )
                            } finally {
                                switchingTargetLanguage = null
                                isLanguageReady = false
                                isLanguageExiting = false
                                languageOverlayProgress.snapTo(0f)
                                languageSwitchJob = null
                            }
                        }
                    }
                }
            }

            val baseConfiguration = LocalConfiguration.current
            val systemLocales = remember(baseConfiguration) {
                Resources.getSystem().configuration.locales
            }
            val targetLocale = remember(rootConfig.appLanguage, systemLocales) {
                resolveTargetLocale(rootConfig.appLanguage, systemLocales)
            }
            val localizedConfiguration = remember(baseConfiguration, targetLocale) {
                Configuration(baseConfiguration).apply {
                    setLocale(targetLocale)
                    setLayoutDirection(targetLocale)
                }
            }
            val localizedContext = remember(this@MainActivity, localizedConfiguration, targetLocale) {
                Locale.setDefault(targetLocale)
                val configContext = this@MainActivity.createConfigurationContext(localizedConfiguration)
                object : ContextWrapper(this@MainActivity) {
                    override fun getResources(): Resources = configContext.resources
                    override fun getAssets(): AssetManager = configContext.assets
                    override fun createConfigurationContext(overrideConfiguration: Configuration): Context {
                        return configContext.createConfigurationContext(overrideConfiguration)
                    }
                }
            }

            val appLocaleResources = remember(localizedConfiguration, localizedContext) {
                AppLocaleResources(
                    configuration = localizedConfiguration,
                    context = localizedContext
                )
            }

            CompositionLocalProvider(
                LocalAppLocaleConfig provides appLocaleResources,
                LocalConfiguration provides localizedConfiguration,
                LocalContext provides localizedContext
            ) {
                ExpressiveCalcTheme(
                    themeMode = rootConfig.themeMode,
                    dynamicColor = rootConfig.useDynamicColor,
                    dynamicColorSource = rootConfig.dynamicColorSource,
                    dynamicColorVibrancy = rootConfig.dynamicColorVibrancy,
                    customAccentArgb = rootConfig.customAccentArgb
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                val p = languageOverlayProgress.value.coerceIn(0f, 1f)
                                if (p > 0f) {
                                    val s = 1f - 0.025f * p
                                    scaleX = s
                                    scaleY = s
                                }
                            }
                    ) {
                        CalculatorScreenHost(
                            viewModel = calculatorViewModel,
                            onSelectAppLanguage = requestAppLanguageChange,
                            localeReloadKey = localeReloadEpoch
                        )
                    }

                    switchingTargetLanguage?.let { targetLang ->
                        LanguageSwitchOverlayDialog(
                            targetLanguage = targetLang,
                            progress = languageOverlayProgress.value,
                            isReady = isLanguageReady,
                            isExiting = isLanguageExiting
                        )
                    }
                }
            }
        }
    }

    @androidx.compose.runtime.Composable
    private fun CalculatorScreenHost(
        viewModel: CalculatorViewModel,
        onSelectAppLanguage: (AppLanguage) -> Unit,
        localeReloadKey: Int
    ) {
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        CalculatorScreen(
            state = uiState,
            viewModel = viewModel,
            onSelectAppLanguage = onSelectAppLanguage,
            localeReloadKey = localeReloadKey
        )
    }

    private fun resolveTargetLocale(appLanguage: AppLanguage, systemLocales: LocaleList): Locale {
        return when (appLanguage) {
            AppLanguage.SYSTEM -> {
                if (!systemLocales.isEmpty) systemLocales[0] else Locale.getDefault()
            }
            AppLanguage.UKRAINIAN -> Locale.forLanguageTag("uk")
            AppLanguage.ENGLISH -> Locale.forLanguageTag("en")
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        applyHighestSupportedRefreshRate()
    }

    override fun onResume() {
        super.onResume()
        applyHighestSupportedRefreshRate()
    }

    override fun onDestroy() {
        displayManager?.unregisterDisplayListener(displayListener)
        super.onDestroy()
    }

    private fun applyHighestSupportedRefreshRate() {
        try {
            val activeDisplay = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                runCatching { display }.getOrNull()
            } else {
                null
            } ?: displayManager?.getDisplay(Display.DEFAULT_DISPLAY)
                ?: @Suppress("DEPRECATION") windowManager.defaultDisplay
                ?: return

            val currentMode = activeDisplay.mode ?: return
            val supportedModes = activeDisplay.supportedModes
            if (supportedModes.isNullOrEmpty()) return

            val bestMode = supportedModes
                .filter {
                    it.physicalWidth == currentMode.physicalWidth &&
                        it.physicalHeight == currentMode.physicalHeight
                }
                .maxByOrNull { it.refreshRate }
                ?: currentMode

            val params = window.attributes
            var updated = false
            if (params.preferredDisplayModeId != bestMode.modeId) {
                params.preferredDisplayModeId = bestMode.modeId
                updated = true
            }
            if (params.preferredRefreshRate != bestMode.refreshRate) {
                params.preferredRefreshRate = bestMode.refreshRate
                updated = true
            }
            if (updated) {
                window.attributes = params
            }
        } catch (_: Throwable) {
            // Gracefully ignore in headless/test environments without full DisplayManager modes
        }
    }
}

