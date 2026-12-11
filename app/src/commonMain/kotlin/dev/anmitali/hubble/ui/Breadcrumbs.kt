package dev.anmitali.hubble.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun Breadcrumbs(root: String, path: String, onOpen: (String) -> Unit) {
    val parts = path.split('/')
    FlowRow(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs)) {
        Crumb(root, onClick = { onOpen("") })
        parts.forEachIndexed { index, part ->
            AppText("/", color = PrimerTheme.colorScheme.fgColorMuted)
            if (index == parts.lastIndex) {
                AppText(part, style = PrimerTheme.typography.title.small)
            } else {
                Crumb(part, onClick = { onOpen(parts.take(index + 1).joinToString("/")) })
            }
        }
    }
}

@Composable
private fun Crumb(text: String, onClick: () -> Unit) {
    AppText(text, modifier = Modifier.clickable(onClick = onClick), color = PrimerTheme.colorScheme.fgColorAccent)
}
