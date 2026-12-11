package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.github.Release
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerBox
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerLabel

@Composable
fun ReleaseList(releases: List<Release>, onOpen: (String) -> Unit) {
    if (releases.isEmpty()) {
        EmptyMessage("No releases")
        return
    }
    PrimerBox(modifier = Modifier.fillMaxWidth()) {
        releases.forEachIndexed { index, release ->
            if (index > 0) PrimerDivider()
            PrimerActionRow(onClick = { onOpen(release.htmlUrl) }) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AppText(release.name?.ifBlank { null } ?: release.tagName, style = PrimerTheme.typography.title.small)
                    if (release.prerelease) PrimerLabel("Pre-release")
                }
                MetaText(listOfNotNull(release.tagName, release.publishedAt?.let(::timeAgo)).joinToString(" · "))
            }
        }
    }
}
