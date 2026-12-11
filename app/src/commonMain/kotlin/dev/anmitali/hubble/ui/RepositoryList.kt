package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerBox
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerLabel

@Composable
fun RepositoryList(client: GitHubClient, repositories: List<Repository>, onOpen: (String) -> Unit) {
    if (repositories.isEmpty()) {
        EmptyMessage("No repositories")
        return
    }
    PrimerBox {
        LazyColumn {
            itemsIndexed(repositories, key = { _, repository -> repository.fullName }) { index, repository ->
                if (index > 0) PrimerDivider()
                RepositoryRow(client, repository, onClick = { onOpen(repository.fullName) })
            }
        }
    }
}

@Composable
private fun RepositoryRow(client: GitHubClient, repository: Repository, onClick: () -> Unit) {
    PrimerActionRow(onClick = onClick) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RemoteAvatar(client, repository.owner.avatarUrl, repository.owner.login, size = 20.dp)
            AppText(
                text = repository.fullName,
                modifier = Modifier.weight(1f, fill = false),
                style = PrimerTheme.typography.title.small,
                color = PrimerTheme.colorScheme.fgColorAccent,
            )
            PrimerLabel(if (repository.private) "Private" else "Public")
        }
        repository.description?.let { AppText(it, color = PrimerTheme.colorScheme.fgColorMuted) }
        RepositoryMeta(repository)
    }
}
