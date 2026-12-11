package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.component.PrimerLabel
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun RepositoryList(
    repositories: List<Repository>,
    listState: LazyListState,
    selected: String?,
    showOwner: Boolean,
    onOpen: (String) -> Unit,
) {
    if (repositories.isEmpty()) {
        EmptyMessage("No repositories")
        return
    }
    LazyColumn(modifier = Modifier.fillMaxSize(), state = listState) {
        items(repositories, key = { it.fullName }) { repository ->
            PrimerActionRow(
                onClick = { onOpen(repository.fullName) },
                selected = repository.fullName == selected,
            ) {
                RepositoryRow(repository, showOwner)
            }
        }
    }
}

@Composable
private fun RepositoryRow(repository: Repository, showOwner: Boolean) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.md),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PrimerIcon(Octicons.Repo, contentDescription = null)
        Column(modifier = Modifier.weight(1f)) {
            AppText(
                text = if (showOwner) repository.fullName else repository.name,
                style = PrimerTheme.typography.title.small,
                maxLines = 1,
            )
            val detail = if (showOwner) repository.description else repository.pushedAt?.let(::timeAgo)
            detail?.let {
                AppText(it, style = PrimerTheme.typography.body.small, color = PrimerTheme.colorScheme.fgColorMuted, maxLines = 1)
            }
        }
        if (repository.private) PrimerLabel("Private")
    }
}
