package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.HomeTab
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.component.PrimerNavItem
import dev.anmitali.primercompose.component.PrimerUnderlineNav
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun HomeScreen(client: GitHubClient, navigator: Navigator, onSignOut: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Header(
            navigation = {
                PrimerUnderlineNav(
                    items = HomeTab.entries.map { PrimerNavItem(it.title, it.icon()) },
                    selectedIndex = navigator.tab.ordinal,
                    onSelect = { navigator.tab = HomeTab.entries[it] },
                    modifier = Modifier.padding(horizontal = PrimerTheme.spacing.space.sm),
                )
            },
        ) {
            PrimerIcon(
                Octicons.MarkGithub,
                contentDescription = null,
                tint = PrimerTheme.colorScheme.fgColorDefault,
                size = 32.dp,
            )
            AppText("Hubble", style = PrimerTheme.typography.title.small)
        }
        Page(modifier = Modifier.weight(1f)) {
            when (navigator.tab) {
                HomeTab.Repositories -> Loading(HomeTab.Repositories, client::ownRepositories) { repositories ->
                    RepositoryList(client, repositories, onOpen = navigator::open)
                }
                HomeTab.Search -> SearchScreen(client, navigator)
                HomeTab.Profile -> ProfileScreen(client, onSignOut)
            }
        }
    }
}

private fun HomeTab.icon() = when (this) {
    HomeTab.Repositories -> Octicons.Repo
    HomeTab.Search -> Octicons.Search
    HomeTab.Profile -> Octicons.Person
}
