package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.User
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant
import dev.anmitali.primercompose.component.PrimerCard
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun ProfileScreen(client: GitHubClient, profile: Remote<User>, onOpenSettings: () -> Unit, onSignOut: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal),
    ) {
        Loading(profile, client::currentUser) { user -> ProfileCard(client, user) }
        PrimerButton(onClick = onOpenSettings, text = "Settings", icon = Octicons.Gear)
        PrimerButton(
            onClick = onSignOut,
            text = "Sign out",
            variant = PrimerButtonVariant.Danger,
            icon = Octicons.SignOut,
        )
    }
}

@Composable
private fun ProfileCard(client: GitHubClient, user: User) {
    PrimerCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.lg),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RemoteAvatar(client, user.avatarUrl, user.login, size = 80.dp)
            Column {
                user.name?.let { AppText(it, style = PrimerTheme.typography.title.medium) }
                AppText(user.login, style = PrimerTheme.typography.body.large, color = PrimerTheme.colorScheme.fgColorMuted)
            }
        }
        user.bio?.let { AppText(it) }
        IconText(Octicons.People, "${user.followers} followers, ${user.following} following")
        IconText(Octicons.Repo, "${user.publicRepos} public repositories")
    }
}
