package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.HomeTab
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.Settings
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository

private val WIDE_LAYOUT_WIDTH = 840.dp
private val LIST_PANE_WIDTH = 272.dp

@Composable
fun HomeScreen(
    client: GitHubClient,
    navigator: Navigator,
    settings: Settings,
    onSettingsChange: (Settings) -> Unit,
    onSignOut: () -> Unit,
) {
    val data = remember(client) { HomeData() }
    val ownList = remember(client) { LazyListState() }
    val found = remember(client, navigator.searchQuery) { Remote<List<Repository>>() }
    val foundList = remember(client, navigator.searchQuery) { LazyListState() }

    LaunchedEffect(client) {
        data.profile.load(client::currentUser)
    }
    LaunchedEffect(client) {
        data.inbox.load(client::inbox)
    }

    val list: @Composable () -> Unit = {
        if (navigator.tab == HomeTab.Search) {
            SearchPane(client, navigator, found, foundList)
        } else {
            RepositoriesPane(client, navigator, data.own, ownList)
        }
    }
    val page: @Composable (Boolean) -> Unit = { wide ->
        when (navigator.tab) {
            HomeTab.Home -> Dashboard(client, navigator, data, wide)
            HomeTab.Issues -> Page(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Loading(data.inbox, client::inbox) { InboxList(it, onOpen = navigator::open) }
            }
            HomeTab.Profile -> Page {
                ProfileScreen(client, data.profile, onOpenSettings = { navigator.select(HomeTab.Settings) }, onSignOut)
            }
            HomeTab.Settings -> Page { SettingsScreen(settings, onSettingsChange) }
            HomeTab.Repositories, HomeTab.Search -> Column(modifier = Modifier.fillMaxSize()) { list() }
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val openRepository = navigator.openRepository
        val hasList = navigator.tab == HomeTab.Repositories || navigator.tab == HomeTab.Search
        if (maxWidth >= WIDE_LAYOUT_WIDTH) {
            Row(modifier = Modifier.fillMaxSize()) {
                Sidebar(
                    selected = navigator.tab,
                    login = data.profile.value?.login,
                    issueCount = data.inbox.value?.size,
                    onSelect = navigator::select,
                )
                VerticalDivider()
                if (hasList) {
                    Column(modifier = Modifier.width(LIST_PANE_WIDTH)) { list() }
                    VerticalDivider()
                }
                Column(modifier = Modifier.weight(1f)) {
                    when {
                        openRepository != null ->
                            RepositoryScreen(client, navigator, openRepository, showBack = !hasList)
                        hasList -> EmptyMessage("Select a repository")
                        else -> page(true)
                    }
                }
            }
        } else if (openRepository != null) {
            RepositoryScreen(client, navigator, openRepository, showBack = true)
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.weight(1f)) { page(false) }
                BottomBar(selected = navigator.tab, onSelect = navigator::select)
            }
        }
    }
}
