package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.github.ContentEntry
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerBox
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun FileList(entries: List<ContentEntry>, onOpenDirectory: (String) -> Unit, onOpenFile: (String) -> Unit) {
    if (entries.isEmpty()) {
        EmptyMessage("This repository is empty")
        return
    }
    PrimerBox(modifier = Modifier.fillMaxWidth()) {
        entries.forEachIndexed { index, entry ->
            if (index > 0) PrimerDivider()
            PrimerActionRow(
                onClick = { if (entry.isDirectory) onOpenDirectory(entry.path) else onOpenFile(entry.path) },
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.md),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val tint = if (entry.isDirectory) {
                        PrimerTheme.colorScheme.fgColorAccent
                    } else {
                        PrimerTheme.colorScheme.fgColorMuted
                    }
                    PrimerIcon(
                        icon = if (entry.isDirectory) Octicons.Directory else Octicons.File,
                        contentDescription = if (entry.isDirectory) "Directory" else "File",
                        tint = tint,
                    )
                    AppText(entry.name, modifier = Modifier.weight(1f), maxLines = 1)
                }
            }
        }
    }
}
