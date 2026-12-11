package dev.anmitali.hubble.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerCard

@Composable
fun RepositoryList(client: GitHubClient, repositories: List<Repository>, onOpen: (String) -> Unit) {
    if (repositories.isEmpty()) {
        EmptyMessage("No repositories")
        return
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(PrimerTheme.spacing.stack.padding.normal),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
    ) {
        items(repositories, key = { it.fullName }) { repository ->
            PrimerCard(modifier = Modifier.fillMaxWidth().clickable { onOpen(repository.fullName) }) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RemoteAvatar(client, repository.owner.avatarUrl, repository.owner.login, size = 24.dp)
                    AppText(
                        text = repository.fullName,
                        style = PrimerTheme.typography.title.small,
                        color = PrimerTheme.colorScheme.fgColorAccent,
                    )
                }
                repository.description?.let { AppText(it) }
                RepositoryLabels(repository)
            }
        }
    }
}
