package dev.anmitali.hubble

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
import dev.anmitali.primercompose.PrimerTheme
import io.ktor.client.HttpClient

@Composable
fun App(
    navigator: Navigator,
    initialToken: String?,
    onTokenChange: (String?) -> Unit,
    initialGuideSeen: Boolean,
    onGuideSeen: () -> Unit,
    contentModifier: Modifier = Modifier,
) {
    val http = remember { HttpClient() }
    DisposableEffect(http) { onDispose { http.close() } }

    var token by remember { mutableStateOf(initialToken) }
    var guideSeen by remember { mutableStateOf(initialGuideSeen) }
    fun changeToken(value: String?) {
        token = value
        navigator.reset()
        onTokenChange(value)
    }

    PrimerTheme {
        Box(modifier = Modifier.fillMaxSize().background(PrimerTheme.colorScheme.bgColorDefault)) {
            Box(modifier = contentModifier.fillMaxSize()) {
                val currentToken = token
                if (currentToken == null && !guideSeen) {
                    GuideScreen(onFinish = {
                        guideSeen = true
                        onGuideSeen()
                    })
                } else if (currentToken == null) {
                    SignInScreen(http = http, onSignedIn = ::changeToken)
                } else {
                    val client = remember(currentToken) { GitHubClient(http, currentToken) { changeToken(null) } }
                    HomeScreen(client = client, navigator = navigator, onSignOut = { changeToken(null) })
                }
            }
        }
    }
}
