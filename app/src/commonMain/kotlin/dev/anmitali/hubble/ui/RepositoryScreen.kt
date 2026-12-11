package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerLabel
import dev.anmitali.primercompose.component.PrimerNavItem
import dev.anmitali.primercompose.component.PrimerUnderlineNav
import dev.anmitali.primercompose.icon.Octicons

private enum class RepositoryTab(val title: String) {
    Readme("README"),
    Issues("Issues"),
}

@Composable
fun RepositoryScreen(client: GitHubClient, fullName: String, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Header {
            PrimerButton(onClick = onBack, text = "Back", icon = Octicons.ArrowLeft)
            AppText(
                text = fullName,
                modifier = Modifier.weight(1f),
                style = PrimerTheme.typography.title.small,
            )
        }
        Page(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Loading(fullName, { client.repository(fullName) }) { repository ->
                RepositoryContent(client, repository)
            }
        }
    }
}

@Composable
private fun RepositoryContent(client: GitHubClient, repository: Repository) {
    var tab by remember { mutableStateOf(RepositoryTab.Readme) }
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal),
    ) {
        PrimerLabel(if (repository.private) "Private" else "Public")
        repository.description?.let { AppText(it, style = PrimerTheme.typography.body.large) }
        RepositoryMeta(repository)
        PrimerButton(
            onClick = { uriHandler.openUri(repository.htmlUrl) },
            text = "Open in browser",
            icon = Octicons.LinkExternal,
        )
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
            RepositoryTab.Readme -> Loading(RepositoryTab.Readme, { client.readme(repository.fullName) }) {
                Readme(it)
            }
            RepositoryTab.Issues -> Loading(RepositoryTab.Issues, { client.openIssues(repository.fullName) }) {
                IssueList(it, onOpen = uriHandler::openUri)
            }
        }
    }
}
