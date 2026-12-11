package dev.anmitali.hubble.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.PinnedRepository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerCard
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.icon.Octicons

private const val WIDE_COLUMNS = 3

@Composable
fun PinnedSection(
    client: GitHubClient,
    pinned: Remote<List<PinnedRepository>>,
    wide: Boolean,
    onOpen: (String) -> Unit,
) {
    Loading(pinned, client::pinnedRepositories) { repositories ->
        if (repositories.isEmpty()) return@Loading
        Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
            AppText("Pinned", style = PrimerTheme.typography.title.small)
            val columns = if (wide) WIDE_COLUMNS else 1
            repositories.chunked(columns).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
                    row.forEach { PinnedCard(it, Modifier.weight(1f), onOpen) }
                    repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun PinnedCard(repository: PinnedRepository, modifier: Modifier, onOpen: (String) -> Unit) {
    PrimerCard(modifier = modifier.fillMaxWidth().clickable { onOpen(repository.nameWithOwner) }) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PrimerIcon(Octicons.Repo, contentDescription = null)
            AppText(repository.name, style = PrimerTheme.typography.title.small, maxLines = 1)
        }
        AppText(repository.description.orEmpty(), color = PrimerTheme.colorScheme.fgColorMuted, maxLines = 1)
        Row(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.lg)) {
            repository.primaryLanguage?.let { Language(it.name) }
            IconText(Octicons.Star, repository.stargazerCount.toString())
        }
    }
}
