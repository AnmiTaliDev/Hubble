package dev.anmitali.hubble

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.ui.GuideScreen
import dev.anmitali.hubble.ui.HomeScreen
import dev.anmitali.hubble.ui.SignInScreen
import dev.anmitali.primercompose.PrimerAppearance
import dev.anmitali.primercompose.PrimerTheme
import io.ktor.client.HttpClient

@Composable
fun App(
    navigator: Navigator,
    initialToken: String?,
    onTokenChange: (String?) -> Unit,
    initialSettings: Settings,
    onSettingsChange: (Settings) -> Unit,
    contentModifier: Modifier = Modifier,
) {
    val http = remember { HttpClient() }
    DisposableEffect(http) { onDispose { http.close() } }

    var token by remember { mutableStateOf(initialToken) }
    var settings by remember { mutableStateOf(initialSettings) }
    fun changeSettings(value: Settings) {
        settings = value
        onSettingsChange(value)
    }
    fun changeToken(value: String?) {
        token = value
        navigator.reset()
        onTokenChange(value)
    }

    val dark = when (settings.theme) {
        ThemeMode.System -> isSystemInDarkTheme()
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
    }
    PrimerTheme(
        appearance = if (dark) PrimerAppearance.Dark else PrimerAppearance.Light,
        reducedMotion = settings.reducedMotion,
    ) {
        Box(modifier = Modifier.fillMaxSize().background(PrimerTheme.colorScheme.bgColorDefault)) {
            Box(modifier = contentModifier.fillMaxSize()) {
                val currentToken = token
                if (currentToken == null && !settings.guideSeen) {
                    GuideScreen(onFinish = { changeSettings(settings.copy(guideSeen = true)) })
                } else if (currentToken == null) {
                    SignInScreen(http = http, onSignedIn = ::changeToken)
                } else {
                    val client = remember(currentToken) { GitHubClient(http, currentToken) { changeToken(null) } }
                    HomeScreen(
                        client = client,
                        navigator = navigator,
                        settings = settings,
                        onSettingsChange = ::changeSettings,
                        onSignOut = { changeToken(null) },
                    )
                }
            }
        }
    }
}
