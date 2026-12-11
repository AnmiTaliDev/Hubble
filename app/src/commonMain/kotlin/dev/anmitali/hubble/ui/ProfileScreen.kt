package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant

@Composable
fun ProfileScreen(client: GitHubClient, onSignOut: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(PrimerTheme.spacing.stack.padding.normal),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal),
    ) {
        PrimerButton(onClick = onSignOut, text = "Sign out", variant = PrimerButtonVariant.Danger)
        Loading("profile", client::currentUser) { user ->
            Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
                RemoteAvatar(client, user.avatarUrl, user.login, size = 96.dp)
                user.name?.let { AppText(it, style = PrimerTheme.typography.title.medium) }
                AppText(user.login, color = PrimerTheme.colorScheme.fgColorMuted)
                user.bio?.let { AppText(it) }
                AppText(
                    text = "Repositories: ${user.publicRepos}, followers: ${user.followers}, following: ${user.following}",
                    color = PrimerTheme.colorScheme.fgColorMuted,
                )
            }
        }
    }
}
