package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerIconButton
import dev.anmitali.primercompose.component.PrimerTextField
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun RepositoriesPane(
    client: GitHubClient,
    navigator: Navigator,
    repositories: Remote<List<Repository>>,
    listState: LazyListState,
) {
    Row(
        modifier = Modifier.padding(PrimerTheme.spacing.space.sm),
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PrimerTextField(
            value = navigator.filter,
            onValueChange = { navigator.filter = it },
            modifier = Modifier.weight(1f),
            placeholder = "Find a repository",
            leadingIcon = Octicons.Search,
        )
        PrimerIconButton(Octicons.Sync, contentDescription = "Refresh", onClick = repositories::reload)
    }
    PrimerDivider()
    Loading(repositories, client::ownRepositories) { all ->
        val matching = all.filter { it.fullName.contains(navigator.filter.trim(), ignoreCase = true) }
        RepositoryList(client, matching, listState, navigator.openRepository, onOpen = navigator::open)
    }
}
