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
                initialGuideSeen = preferences.getBoolean(GUIDE_KEY, false),
                onGuideSeen = { preferences.edit().putBoolean(GUIDE_KEY, true).apply() },
                contentModifier = Modifier.safeDrawingPadding(),
            )
        }
    }
}
