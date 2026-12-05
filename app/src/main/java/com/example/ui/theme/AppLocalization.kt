package com.example.ui.theme

import android.content.Context
import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext

@Immutable
data class AppLocaleResources(
    val configuration: Configuration,
    val context: Context
)

/**
 * Carries the active in-app locale Configuration/Context across separate Android Windows
 * (ModalBottomSheet, Dialog, AlertDialog, DropdownMenu), because AndroidComposeView inside
 * those windows re-provides LocalConfiguration and LocalContext with the Activity's default values.
 */
val LocalAppLocaleConfig = compositionLocalOf<AppLocaleResources?> { null }

@Composable
fun WithLocalizedResources(
    content: @Composable () -> Unit
) {
    val localeRes = LocalAppLocaleConfig.current
    if (localeRes != null) {
        CompositionLocalProvider(
            LocalConfiguration provides localeRes.configuration,
            LocalContext provides localeRes.context,
            content = content
        )
    } else {
        content()
    }
}
