package dev.anmitali.hubble.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Issue
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant
import dev.anmitali.primercompose.component.PrimerCard

private enum class RepositoryTab(val title: String) {
    Readme("README"),
    Issues("Issues"),
}

@Composable
fun RepositoryScreen(client: GitHubClient, fullName: String, onBack: () -> Unit) {
    var tab by remember { mutableStateOf(RepositoryTab.Readme) }
    val uriHandler = LocalUriHandler.current

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(PrimerTheme.spacing.stack.padding.normal),
            verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
        ) {
            PrimerButton(onClick = onBack, text = "Back")
            AppText(fullName, style = PrimerTheme.typography.title.medium)
        }
        Loading(fullName, { client.repository(fullName) }) { repository ->
            Column(modifier = Modifier.fillMaxSize()) {
                RepositorySummary(repository, onOpenInBrowser = { uriHandler.openUri(repository.htmlUrl) })
                Row(
                    modifier = Modifier.padding(PrimerTheme.spacing.stack.padding.normal),
                    horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
                ) {
                    RepositoryTab.entries.forEach { entry ->
                        PrimerButton(
                            onClick = { tab = entry },
                            text = entry.title,
                            variant = if (entry == tab) PrimerButtonVariant.Primary else PrimerButtonVariant.Default,
                        )
                    }
                }
                when (tab) {
                    RepositoryTab.Readme -> Loading(RepositoryTab.Readme, { client.readme(fullName) }) { readme ->
                        ReadmeText(readme)
                    }
                    RepositoryTab.Issues -> Loading(RepositoryTab.Issues, { client.openIssues(fullName) }) { issues ->
                        IssueList(issues, onOpen = uriHandler::openUri)
                    }
                }
            }
        }
    }
}

@Composable
private fun RepositorySummary(repository: Repository, onOpenInBrowser: () -> Unit) {
    Column(
        modifier = Modifier.padding(horizontal = PrimerTheme.spacing.stack.padding.normal),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
    ) {
        repository.description?.let { AppText(it) }
        RepositoryLabels(repository)
        PrimerButton(onClick = onOpenInBrowser, text = "Open in browser")
    }
}

@Composable
private fun ReadmeText(readme: String?) {
    if (readme == null) {
        EmptyMessage("No README")
        return
    }
    val lines = remember(readme) { readme.lines() }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(PrimerTheme.spacing.stack.padding.normal),
    ) {
        items(lines) { AppText(it) }
    }
}

@Composable
private fun IssueList(issues: List<Issue>, onOpen: (String) -> Unit) {
    if (issues.isEmpty()) {
        EmptyMessage("No open issues")
        return
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(PrimerTheme.spacing.stack.padding.normal),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
    ) {
        items(issues, key = { it.number }) { issue ->
            PrimerCard(modifier = Modifier.fillMaxWidth().clickable { onOpen(issue.htmlUrl) }) {
                AppText(issue.title, style = PrimerTheme.typography.title.small)
                AppText(
                    text = listOfNotNull("#${issue.number}", issue.user?.login).joinToString(" by "),
                    style = PrimerTheme.typography.caption,
                    color = PrimerTheme.colorScheme.fgColorMuted,
                )
            }
        }
    }
}
