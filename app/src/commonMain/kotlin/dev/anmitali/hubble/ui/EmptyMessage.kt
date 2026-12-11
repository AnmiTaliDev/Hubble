package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun EmptyMessage(text: String) {
    AppText(
        text = text,
        modifier = Modifier.padding(PrimerTheme.spacing.stack.padding.normal),
        color = PrimerTheme.colorScheme.fgColorMuted,
    )
}
