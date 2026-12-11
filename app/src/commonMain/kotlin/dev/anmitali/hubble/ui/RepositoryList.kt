package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerLabel

@Composable
fun RepositoryList(
    client: GitHubClient,
    repositories: List<Repository>,
    listState: LazyListState,
    selected: String?,
    onOpen: (String) -> Unit,
) {
    if (repositories.isEmpty()) {
        EmptyMessage("No repositories")
        return
    }
    LazyColumn(modifier = Modifier.fillMaxSize(), state = listState) {
        items(repositories, key = { it.fullName }) { repository ->
            RepositoryRow(
                client = client,
                repository = repository,
                selected = repository.fullName == selected,
                onClick = { onOpen(repository.fullName) },
            )
            PrimerDivider()
        }
    }
}

@Composable
private fun RepositoryRow(client: GitHubClient, repository: Repository, selected: Boolean, onClick: () -> Unit) {
    PrimerActionRow(onClick = onClick, selected = selected) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RemoteAvatar(client, repository.owner.avatarUrl, repository.owner.login, size = 20.dp)
            AppText(
                text = repository.fullName,
                modifier = Modifier.weight(1f),
                style = PrimerTheme.typography.title.small,
                color = PrimerTheme.colorScheme.fgColorAccent,
                maxLines = 1,
            )
            if (repository.private) PrimerLabel("Private")
        }
        repository.description?.let { AppText(it, color = PrimerTheme.colorScheme.fgColorMuted, maxLines = 2) }
        RepositoryMeta(repository)
    }
}
