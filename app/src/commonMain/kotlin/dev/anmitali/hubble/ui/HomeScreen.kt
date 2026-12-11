package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.HomeTab
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant

@Composable
fun HomeScreen(client: GitHubClient, navigator: Navigator, onSignOut: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.padding(PrimerTheme.spacing.stack.padding.normal),
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
        ) {
            HomeTab.entries.forEach { tab ->
                PrimerButton(
                    onClick = { navigator.tab = tab },
                    text = tab.title,
                    variant = if (tab == navigator.tab) PrimerButtonVariant.Primary else PrimerButtonVariant.Default,
                )
            }
        }
        when (navigator.tab) {
            HomeTab.Repositories -> Loading(HomeTab.Repositories, client::ownRepositories) { repositories ->
                RepositoryList(client, repositories, onOpen = navigator::open)
            }
            HomeTab.Search -> SearchScreen(client, navigator)
            HomeTab.Profile -> ProfileScreen(client, onSignOut)
        }
    }
}
