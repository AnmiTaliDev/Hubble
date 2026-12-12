package dev.anmitali.hubble

import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.compose.ui.res.loadImageBitmap
import androidx.compose.ui.res.useResource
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
        icon = remember { useResource("icon.png", ::loadImageBitmap).let(::BitmapPainter) },
        state = rememberWindowState(size = DpSize(1200.dp, 800.dp)),
        onKeyEvent = { event -> handleShortcut(event, navigator) },
    ) {
        val initialToken = remember { readToken() }
        App(navigator = navigator, initialToken = initialToken, onTokenChange = ::writeToken)
    }
}

private fun handleShortcut(event: KeyEvent, navigator: Navigator): Boolean {
    if (event.type != KeyEventType.KeyDown) return false
    if (event.key == Key.Escape && navigator.canGoBack) {
        navigator.back()
        return true
    }
    if (event.key == Key.K && event.isCtrlPressed) {
        navigator.jumpToRepository()
        return true
    }
    return false
}
