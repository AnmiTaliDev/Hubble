package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Issue
import dev.anmitali.hubble.github.Release
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerNavItem
import dev.anmitali.primercompose.component.PrimerUnderlineNav
import dev.anmitali.primercompose.icon.Octicons

private enum class RepositoryTab(val title: String) {
    Code("Code"),
    Issues("Issues"),
    PullRequests("Pull requests"),
    Releases("Releases"),
}

@Composable
fun RepositoryScreen(client: GitHubClient, navigator: Navigator, fullName: String, showBack: Boolean) {
    key(fullName) {
        val repository = remember { Remote<Repository>() }
        Page(modifier = Modifier.verticalScroll(rememberScrollState())) {
            Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal)) {
                RepositoryHeader(fullName, repository.value, onBack = if (showBack) navigator::back else null)
                Loading(repository, { client.repository(fullName) }) { RepositoryContent(client, navigator, it) }
            }
        }
    }
}

@Composable
private fun RepositoryContent(client: GitHubClient, navigator: Navigator, repository: Repository) {
    var tab by remember { mutableStateOf(RepositoryTab.Code) }
    val items = remember { Remote<List<Issue>>() }
    val releases = remember { Remote<List<Release>>() }
    val uriHandler = LocalUriHandler.current
    LaunchedEffect(items) {
        items.load { client.openItems(repository.fullName) }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal),
    ) {
        Column {
            val loaded = items.value
            val issueCount = loaded?.count { it.pullRequest == null }
            val pullRequestCount = loaded?.count { it.pullRequest != null }
            PrimerUnderlineNav(
                items = listOf(
                    PrimerNavItem(RepositoryTab.Code.title, Octicons.File),
                    PrimerNavItem(RepositoryTab.Issues.title, Octicons.IssueOpened, issueCount),
                    PrimerNavItem(RepositoryTab.PullRequests.title, Octicons.GitPullRequest, pullRequestCount),
                    PrimerNavItem(RepositoryTab.Releases.title, Octicons.Tag),
                ),
                selectedIndex = tab.ordinal,
                onSelect = { tab = RepositoryTab.entries[it] },
            )
            PrimerDivider()
        }
        when (tab) {
            RepositoryTab.Code -> CodeTab(client, navigator, repository)
            RepositoryTab.Issues -> Loading(items, { client.openItems(repository.fullName) }) { all ->
                IssueList(all.filter { it.pullRequest == null }, "No open issues", onOpen = uriHandler::openUri)
            }
            RepositoryTab.PullRequests -> Loading(items, { client.openItems(repository.fullName) }) { all ->
                IssueList(all.filter { it.pullRequest != null }, "No open pull requests", onOpen = uriHandler::openUri)
            }
            RepositoryTab.Releases -> Loading(releases, { client.releases(repository.fullName) }) {
                ReleaseList(it, onOpen = uriHandler::openUri)
            }
        }
    }
}
