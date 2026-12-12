package dev.anmitali.hubble

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

private const val TOKEN_KEY = "token"
private const val GUIDE_KEY = "guide_seen"
private const val THEME_KEY = "theme"
private const val MOTION_KEY = "reduced_motion"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val preferences = getSharedPreferences("hubble", MODE_PRIVATE)
        setContent {
            val navigator = remember { Navigator() }
            BackHandler(enabled = navigator.canGoBack) { navigator.back() }
            App(
                navigator = navigator,
                initialToken = preferences.getString(TOKEN_KEY, null),
                onTokenChange = { token -> preferences.edit().putString(TOKEN_KEY, token).apply() },
                initialSettings = Settings(
                    theme = ThemeMode.entries.firstOrNull { it.name == preferences.getString(THEME_KEY, null) }
                        ?: ThemeMode.System,
                    reducedMotion = preferences.getBoolean(MOTION_KEY, false),
                    guideSeen = preferences.getBoolean(GUIDE_KEY, false),
                ),
                onSettingsChange = { settings ->
                    preferences.edit()
                        .putString(THEME_KEY, settings.theme.name)
                        .putBoolean(MOTION_KEY, settings.reducedMotion)
                        .putBoolean(GUIDE_KEY, settings.guideSeen)
                        .apply()
                },
                contentModifier = Modifier.safeDrawingPadding(),
            )
        }
    }
}
