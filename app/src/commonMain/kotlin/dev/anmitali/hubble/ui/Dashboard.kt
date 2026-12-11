package dev.anmitali.hubble.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.HomeTab
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.component.PrimerIconButton
import dev.anmitali.primercompose.icon.Octicons

private const val ATTENTION_LIMIT = 5
private const val RECENT_LIMIT = 5

@Composable
fun Dashboard(client: GitHubClient, navigator: Navigator, data: HomeData, wide: Boolean) {
    Page(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.spacious),
        ) {
            Greeting(client, navigator, data, wide)
            PinnedSection(client, data.pinned, wide, onOpen = navigator::open)
            if (wide) {
                Row(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.spacious)) {
                    Column(modifier = Modifier.weight(1f)) { Attention(client, navigator, data) }
                    Column(modifier = Modifier.width(240.dp)) { Recent(client, navigator, data) }
                }
            } else {
                Attention(client, navigator, data)
                Recent(client, navigator, data)
            }
        }
    }
}

@Composable
private fun Greeting(client: GitHubClient, navigator: Navigator, data: HomeData, wide: Boolean) {
    val user = data.profile.value
    Row(
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.md),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            val name = user?.name?.substringBefore(' ')?.ifBlank { null } ?: user?.login
            AppText(
                text = if (name == null) "Welcome back" else "Welcome back, $name",
                style = PrimerTheme.typography.title.medium,
            )
            data.inbox.value?.let {
                val summary = if (it.isEmpty()) "Nothing is waiting for you" else "Open items for you: ${it.size}"
                AppText(summary, color = PrimerTheme.colorScheme.fgColorMuted)
            }
        }
        if (wide) {
            PrimerButton(onClick = navigator::jumpToRepository, text = "Jump to a repository", icon = Octicons.Search)
        } else if (user != null) {
            Column(modifier = Modifier.clickable { navigator.select(HomeTab.Profile) }) {
                RemoteAvatar(client, user.avatarUrl, user.login, size = 40.dp)
            }
        } else {
            PrimerIconButton(Octicons.Person, "Profile", onClick = { navigator.select(HomeTab.Profile) })
        }
    }
}

@Composable
private fun Attention(client: GitHubClient, navigator: Navigator, data: HomeData) {
    Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
        AppText("Needs your attention", style = PrimerTheme.typography.title.small)
        Loading(data.inbox, client::inbox) { items ->
            InboxList(items.take(ATTENTION_LIMIT), onOpen = navigator::open)
            if (items.size > ATTENTION_LIMIT) {
                PrimerButton(
                    onClick = { navigator.select(HomeTab.Issues) },
                    text = "Show all ${items.size}",
                    modifier = Modifier.padding(top = PrimerTheme.spacing.space.sm),
                )
            }
        }
    }
}

@Composable
private fun Recent(client: GitHubClient, navigator: Navigator, data: HomeData) {
    Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
        AppText("Recently pushed", style = PrimerTheme.typography.title.small)
        Loading(data.own, client::ownRepositories) { repositories ->
            Column {
                repositories.sortedByDescending { it.pushedAt }.take(RECENT_LIMIT).forEach {
                    RecentRow(it, onClick = { navigator.open(it.fullName) })
                }
            }
        }
    }
}

@Composable
private fun RecentRow(repository: Repository, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = PrimerTheme.spacing.space.sm),
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.md),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PrimerIcon(Octicons.Repo, contentDescription = null)
        Column {
            AppText(repository.name, style = PrimerTheme.typography.title.small, maxLines = 1)
            repository.pushedAt?.let { MetaText(timeAgo(it)) }
        }
    }
}
