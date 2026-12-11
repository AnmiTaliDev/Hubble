package dev.anmitali.hubble

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Hubble") {
        val navigator = remember { Navigator() }
        val initialToken = remember { readToken() }
        App(navigator = navigator, initialToken = initialToken, onTokenChange = ::writeToken)
    }
}
