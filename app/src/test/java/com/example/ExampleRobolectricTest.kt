package com.example

import android.content.Context
import android.content.ContextWrapper
import android.content.res.AssetManager
import android.content.res.Configuration
import android.content.res.Resources
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasScrollToKeyAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToKey
import androidx.test.core.app.ApplicationProvider
import com.example.ui.CalculatorUiState
import com.example.ui.components.PanelLayoutPreviewCard
import com.example.ui.theme.AppLocaleResources
import com.example.ui.theme.ExpressiveCalcTheme
import com.example.ui.theme.LocalAppLocaleConfig
import com.example.ui.theme.WithLocalizedResources
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Locale

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("ExpressiveCalc", appName)
    }

    @Test
    fun `english and ukrainian locales resolve settings strings`() {
        val baseContext = ApplicationProvider.getApplicationContext<Context>()

        val enConfig = Configuration(baseContext.resources.configuration).apply {
            setLocale(Locale.forLanguageTag("en"))
        }
        val enContext = baseContext.createConfigurationContext(enConfig)
        assertEquals("App language", enContext.getString(R.string.settings_section_language))
        assertEquals("System", enContext.getString(R.string.settings_language_system))
        assertEquals("Settings", enContext.getString(R.string.settings_title))
        assertEquals("Calculation history", enContext.getString(R.string.history_title))

        val ukConfig = Configuration(baseContext.resources.configuration).apply {
            setLocale(Locale.forLanguageTag("uk"))
        }
        val ukContext = baseContext.createConfigurationContext(ukConfig)
        assertEquals("Мова інтерфейсу", ukContext.getString(R.string.settings_section_language))
        assertEquals("Системна", ukContext.getString(R.string.settings_language_system))
        assertEquals("Налаштування", ukContext.getString(R.string.settings_title))
        assertEquals("Історія обчислень", ukContext.getString(R.string.history_title))
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Test
    fun `withLocalizedResources updates strings inside ModalBottomSheet window dynamically`() {
        val baseContext = ApplicationProvider.getApplicationContext<Context>()

        fun makeLocaleRes(tag: String): AppLocaleResources {
            val locale = Locale.forLanguageTag(tag)
            val cfg = Configuration(baseContext.resources.configuration).apply {
                setLocale(locale)
                setLayoutDirection(locale)
            }
            val cfgCtx = baseContext.createConfigurationContext(cfg)
            val wrapped = object : ContextWrapper(baseContext) {
                override fun getResources(): Resources = cfgCtx.resources
                override fun getAssets(): AssetManager = cfgCtx.assets
                override fun createConfigurationContext(overrideConfiguration: Configuration): Context {
                    return cfgCtx.createConfigurationContext(overrideConfiguration)
                }
            }
            return AppLocaleResources(configuration = cfg, context = wrapped)
        }

        var activeLocaleRes by mutableStateOf(makeLocaleRes("uk"))

        composeTestRule.setContent {
            CompositionLocalProvider(LocalAppLocaleConfig provides activeLocaleRes) {
                MaterialTheme {
                    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                    ModalBottomSheet(
                        onDismissRequest = {},
                        sheetState = sheetState
                    ) {
                        WithLocalizedResources {
                            Text(
                                text = stringResource(R.string.settings_title),
                                modifier = Modifier.testTag("sheet_settings_title")
                            )
                            Text(
                                text = stringResource(R.string.settings_section_language),
                                modifier = Modifier.testTag("sheet_language_title")
                            )
                        }
                    }
                }
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("sheet_settings_title").assertTextEquals("Налаштування")
        composeTestRule.onNodeWithTag("sheet_language_title").assertTextEquals("Мова інтерфейсу")

        activeLocaleRes = makeLocaleRes("en")
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("sheet_settings_title").assertTextEquals("Settings")
        composeTestRule.onNodeWithTag("sheet_language_title").assertTextEquals("App language")
    }

    @Test
    @Config(qualifiers = "w411dp-h891dp")
    fun `panel layout preview card renders expressive keys and toggles fx strip`() {
        val baseContext = ApplicationProvider.getApplicationContext<Context>()
        val ukCfg = Configuration(baseContext.resources.configuration).apply {
            setLocale(Locale.forLanguageTag("uk"))
        }
        val ukCtx = baseContext.createConfigurationContext(ukCfg)

        composeTestRule.setContent {
            CompositionLocalProvider(
                LocalAppLocaleConfig provides AppLocaleResources(ukCfg, ukCtx)
            ) {
                WithLocalizedResources {
                    ExpressiveCalcTheme {
                        PanelLayoutPreviewCard(state = CalculatorUiState())
                    }
                }
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("settings_layout_preview_canvas").assertIsDisplayed()
        composeTestRule.onNodeWithTag("preview_fx_inv").assertIsDisplayed()
        composeTestRule.onNodeWithTag("preview_key_0").assertIsDisplayed()
        composeTestRule.onNodeWithTag("preview_key_5").assertIsDisplayed()
        composeTestRule.onNodeWithTag("preview_key_eq").assertIsDisplayed()
        composeTestRule.onNodeWithText("fx відкрито").assertIsDisplayed()
        composeTestRule.onNodeWithText("= 96").assertIsDisplayed()

        // Interactive live calculation inside preview: AC -> 7 + 8 = 15
        composeTestRule.onNodeWithTag("preview_key_ac").performClick()
        composeTestRule.onNodeWithTag("preview_key_7").performClick()
        composeTestRule.onNodeWithTag("preview_key_add").performClick()
        composeTestRule.onNodeWithTag("preview_key_8").performClick()
        composeTestRule.onNodeWithTag("preview_key_eq").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("15").assertIsDisplayed()

        // Collapse fx strip cleanly
        composeTestRule.onNodeWithTag("settings_layout_preview_toggle_fx").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("fx згорнуто").assertIsDisplayed()
    }

    @Test
    @Config(qualifiers = "w411dp-h891dp")
    fun `settings bottom sheet scrolls smoothly through grouped slices and switches design tabs`() {
        val baseContext = ApplicationProvider.getApplicationContext<Context>()
        val ukCfg = Configuration(baseContext.resources.configuration).apply {
            setLocale(Locale.forLanguageTag("uk"))
        }
        val ukCtx = baseContext.createConfigurationContext(ukCfg)
        var designTab by mutableStateOf(0)

        composeTestRule.setContent {
            CompositionLocalProvider(
                LocalAppLocaleConfig provides AppLocaleResources(ukCfg, ukCtx)
            ) {
                WithLocalizedResources {
                    ExpressiveCalcTheme {
                        com.example.ui.components.SettingsBottomSheet(
                            state = CalculatorUiState(
                                settingsDesignTab = designTab,
                                ambientDisplayGlow = true,
                                pressSparksEnabled = true
                            ),
                            onDismiss = {},
                            onSaveScrollPosition = { _, _ -> },
                            onToggleVibrationExpanded = {},
                            onToggleDynamicColorExpanded = {},
                            onSelectDesignTab = { designTab = it },
                            onSelectAppLanguage = {},
                            onToggleSound = {},
                            onChangeSoundVolume = {},
                            onPreviewSoundVolume = {},
                            onToggleVibration = {},
                            onSelectHapticIntensity = {},
                            onToggleHapticAccentEquals = {},
                            onTestHaptic = {},
                            onSelectThemeMode = {},
                            onToggleDynamicColor = {},
                            onSelectDynamicColorSource = {},
                            onSelectDynamicColorVibrancy = {},
                            onToggleColorTintOperators = {},
                            onToggleColorTintUtilities = {},
                            onToggleColorTintDigits = {},
                            onToggleColorTintFx = {},
                            onSelectCustomAccentArgb = {},
                            onSelectButtonShape = {},
                            onChangeKeypadScale = {},
                            onChangeFxScale = {},
                            onSelectGlowTarget = {},
                            onChangeGlowIntensity = {},
                            onSelectResultAnimStyle = {},
                            onTogglePressSparks = {},
                            onSelectExpressiveTouchStyle = {},
                            onToggleGlowBreathing = {},
                            onToggleLivePreview = {},
                            onToggleAmbientDisplayGlow = {},
                            onSelectDisplayGlowStyle = {},
                            onChangeDisplayGlowIntensity = {},
                            onSelectDisplayGlowColorPreset = {},
                            onSelectDisplayGlowCustomArgb = {},
                            onResetDefaults = {}
                        )
                    }
                }
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("settings_modal_sheet").assertIsDisplayed()
        composeTestRule.onNode(hasScrollToKeyAction()).performScrollToKey("design_tabs")
        composeTestRule.onNodeWithTag("settings_design_tab_shape").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNode(hasScrollToKeyAction()).performScrollToKey("design_keypad_scale")
        composeTestRule.onNodeWithTag("settings_keypad_scale_slider").assertIsDisplayed()
        composeTestRule.onNode(hasScrollToKeyAction()).performScrollToKey("section_reset")
        composeTestRule.onNodeWithTag("settings_reset_defaults_button").assertIsDisplayed()
    }
}
