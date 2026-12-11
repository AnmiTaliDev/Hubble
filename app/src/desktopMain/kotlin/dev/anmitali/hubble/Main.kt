package dev.anmitali.hubble

import androidx.compose.runtime.remember
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    val navigator = remember { Navigator() }
    Window(
        onCloseRequest = ::exitApplication,
        title = "Hubble",
        state = rememberWindowState(size = DpSize(1200.dp, 800.dp)),
        onKeyEvent = { event ->
            val goBack = event.type == KeyEventType.KeyDown && event.key == Key.Escape && navigator.canGoBack
            if (goBack) navigator.back()
            goBack
        },
    ) {
        val initialToken = remember { readToken() }
        App(navigator = navigator, initialToken = initialToken, onTokenChange = ::writeToken)
    }
}
