package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun RepositoryMeta(repository: Repository) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.lg),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
    ) {
        repository.language?.let { Language(it) }
        IconText(Octicons.Star, compactCount(repository.stars))
        IconText(Octicons.RepoForked, compactCount(repository.forks))
        MetaText("Updated ${repository.updatedAt.substringBefore('T')}")
    }
}

@Composable
fun IconText(icon: ImageVector, text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PrimerIcon(icon, contentDescription = null)
        MetaText(text)
    }
}

@Composable
fun MetaText(text: String) {
    AppText(text, style = PrimerTheme.typography.body.small, color = PrimerTheme.colorScheme.fgColorMuted)
}

@Composable
private fun Language(language: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val color = languageColor(language) ?: PrimerTheme.colorScheme.borderColorEmphasis
        Box(Modifier.size(12.dp).background(color, CircleShape))
        MetaText(language)
    }
}

private fun compactCount(count: Int): String =
    if (count < 1000) count.toString() else "${count / 1000}.${count % 1000 / 100}k"
