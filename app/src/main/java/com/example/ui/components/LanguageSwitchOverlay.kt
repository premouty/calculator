package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import com.example.R
import com.example.data.preferences.AppLanguage
import com.example.ui.theme.WithLocalizedResources

@Composable
fun LanguageSwitchOverlayDialog(
    targetLanguage: AppLanguage,
    progress: Float,
    isReady: Boolean,
    isExiting: Boolean
) {
    val clamped = progress.coerceIn(0f, 1f)

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        WithLocalizedResources {
            val languageLabel = when (targetLanguage) {
                AppLanguage.SYSTEM -> stringResource(R.string.settings_language_system)
                AppLanguage.UKRAINIAN -> stringResource(R.string.settings_language_ukrainian)
                AppLanguage.ENGLISH -> stringResource(R.string.settings_language_english)
            }
            val applyingLabel = when (targetLanguage) {
                AppLanguage.UKRAINIAN -> "Застосування мови…"
                AppLanguage.ENGLISH -> "Applying language…"
                AppLanguage.SYSTEM -> stringResource(R.string.language_applying_title)
            }
            val readyLabel = when (targetLanguage) {
                AppLanguage.UKRAINIAN -> "Готово"
                AppLanguage.ENGLISH -> "Ready"
                AppLanguage.SYSTEM -> stringResource(R.string.language_applying_ready)
            }

            val dialogView = LocalView.current
            SideEffect {
                (dialogView.parent as? DialogWindowProvider)?.window?.setDimAmount(0f)
            }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.88f * clamped))
                .testTag("language_switch_overlay"),
            contentAlignment = Alignment.Center
        ) {
            val cardScale = if (isExiting) {
                1f + 0.04f * (1f - clamped)
            } else {
                0.90f + 0.10f * clamped
            }

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 6.dp,
                shadowElevation = 12.dp,
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.32f)
                ),
                modifier = Modifier
                    .padding(horizontal = 32.dp)
                    .widthIn(min = 216.dp, max = 280.dp)
                    .graphicsLayer {
                        scaleX = cardScale
                        scaleY = cardScale
                        alpha = clamped
                    }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 28.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier.size(56.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (!isReady) {
                            CircularProgressIndicator(
                                strokeWidth = 3.dp,
                                strokeCap = StrokeCap.Round,
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        AnimatedContent(
                            targetState = isReady,
                            transitionSpec = {
                                (fadeIn(tween(160)) + scaleIn(initialScale = 0.68f)) togetherWith
                                    (fadeOut(tween(120)) + scaleOut(targetScale = 0.72f))
                            },
                            label = "language_overlay_icon"
                        ) { ready ->
                            if (ready) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }
                            } else {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Translate,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = languageLabel,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        AnimatedContent(
                            targetState = isReady,
                            transitionSpec = {
                                fadeIn(tween(150)) togetherWith fadeOut(tween(110))
                            },
                            label = "language_overlay_status"
                        ) { ready ->
                            Text(
                                text = if (ready) readyLabel else applyingLabel,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (ready) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
        }
    }
}
