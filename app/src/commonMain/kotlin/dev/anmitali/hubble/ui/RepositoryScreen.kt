package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Issue
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerIconButton
import dev.anmitali.primercompose.component.PrimerNavItem
import dev.anmitali.primercompose.component.PrimerUnderlineNav
import dev.anmitali.primercompose.icon.Octicons

private enum class RepositoryTab(val title: String) {
    Readme("README"),
    Issues("Issues"),
}

@Composable
fun RepositoryScreen(client: GitHubClient, fullName: String, onBack: (() -> Unit)?) {
    val uriHandler = LocalUriHandler.current
    key(fullName) {
        val repository = remember { Remote<Repository>() }
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(PrimerTheme.spacing.space.sm),
                horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (onBack != null) {
                    PrimerIconButton(Octicons.ArrowLeft, contentDescription = "Back", onClick = onBack)
                }
                AppText(
                    text = fullName,
                    modifier = Modifier.weight(1f).padding(start = PrimerTheme.spacing.space.sm),
                    style = PrimerTheme.typography.title.small,
                    maxLines = 1,
                )
                PrimerIconButton(
                    Octicons.LinkExternal,
                    contentDescription = "Open in browser",
                    onClick = { uriHandler.openUri("https://github.com/$fullName") },
                )
            }
            PrimerDivider()
            Page(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                Loading(repository, { client.repository(fullName) }) { RepositoryContent(client, it) }
            }
        }
    }
}

@Composable
private fun RepositoryContent(client: GitHubClient, repository: Repository) {
    var tab by remember { mutableStateOf(RepositoryTab.Readme) }
    val readme = remember { Remote<String?>() }
    val issues = remember { Remote<List<Issue>>() }
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal),
    ) {
        repository.description?.let { AppText(it, style = PrimerTheme.typography.body.large) }
        RepositoryMeta(repository)
        Column {
            PrimerUnderlineNav(
                items = RepositoryTab.entries.map {
                    PrimerNavItem(it.title, if (it == RepositoryTab.Readme) Octicons.Book else Octicons.IssueOpened)
                },
                selectedIndex = tab.ordinal,
                onSelect = { tab = RepositoryTab.entries[it] },
            )
            PrimerDivider()
        }
        when (tab) {
            RepositoryTab.Readme -> Loading(readme, { client.readme(repository.fullName) }) { Readme(it) }
            RepositoryTab.Issues -> Loading(issues, { client.openIssues(repository.fullName) }) {
                IssueList(it, onOpen = uriHandler::openUri)
            }
        }
    }
}
