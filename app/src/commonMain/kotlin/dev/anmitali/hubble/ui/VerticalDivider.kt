package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun VerticalDivider() {
    Box(
        Modifier
            .fillMaxHeight()
            .width(PrimerTheme.borderWidth.thin)
            .background(PrimerTheme.colorScheme.borderColorDefault),
    )
}
