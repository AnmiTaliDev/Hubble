package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.HomeTab
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.hubble.github.User

private val WIDE_LAYOUT_WIDTH = 840.dp
private val LIST_PANE_WIDTH = 380.dp

@Composable
fun HomeScreen(client: GitHubClient, navigator: Navigator, onSignOut: () -> Unit) {
    val own = remember(client) { Remote<List<Repository>>() }
    val ownList = remember(client) { LazyListState() }
    val found = remember(client, navigator.searchQuery) { Remote<List<Repository>>() }
    val foundList = remember(client, navigator.searchQuery) { LazyListState() }
    val profile = remember(client) { Remote<User>() }

    val list: @Composable () -> Unit = {
        if (navigator.tab == HomeTab.Search) {
            SearchPane(client, navigator, found, foundList)
        } else {
            RepositoriesPane(client, navigator, own, ownList)
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val openRepository = navigator.openRepository
        if (maxWidth >= WIDE_LAYOUT_WIDTH) {
            Row(modifier = Modifier.fillMaxSize()) {
                Sidebar(selected = navigator.tab, onSelect = navigator::select)
                VerticalDivider()
                if (navigator.tab == HomeTab.Profile) {
                    Page(modifier = Modifier.weight(1f)) { ProfileScreen(client, profile, onSignOut) }
                } else {
                    Column(modifier = Modifier.width(LIST_PANE_WIDTH)) { list() }
                    VerticalDivider()
                    Column(modifier = Modifier.weight(1f)) {
                        if (openRepository == null) {
                            EmptyMessage("Select a repository")
                        } else {
                            RepositoryScreen(client, openRepository, onBack = null)
                        }
                    }
                }
            }
        } else if (openRepository != null) {
            RepositoryScreen(client, openRepository, onBack = navigator::back)
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.weight(1f)) {
                    if (navigator.tab == HomeTab.Profile) {
                        Page { ProfileScreen(client, profile, onSignOut) }
                    } else {
                        list()
                    }
                }
                BottomBar(selected = navigator.tab, onSelect = navigator::select)
            }
        }
    }
}
