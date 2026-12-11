package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.AnnotatedString
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant
import dev.anmitali.primercompose.component.PrimerIconButton
import dev.anmitali.primercompose.component.PrimerLabel
import dev.anmitali.primercompose.icon.Octicons

@Suppress("DEPRECATION")
@Composable
fun RepositoryHeader(fullName: String, repository: Repository?, onBack: (() -> Unit)?) {
    val clipboard = LocalClipboardManager.current
    val uriHandler = LocalUriHandler.current

    Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBack != null) PrimerIconButton(Octicons.ArrowLeft, contentDescription = "Back", onClick = onBack)
            AppText(
                text = fullName.substringAfter('/'),
                modifier = Modifier.weight(1f, fill = false),
                style = PrimerTheme.typography.title.medium,
                maxLines = 1,
            )
            if (repository != null) PrimerLabel(if (repository.private) "Private" else "Public")
        }
        MetaText(fullName.substringBefore('/'))
        if (repository == null) return@Column
        repository.description?.let { AppText(it, color = PrimerTheme.colorScheme.fgColorMuted) }
        RepositoryMeta(repository)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
            verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
        ) {
            PrimerButton(
                onClick = { clipboard.setText(AnnotatedString(repository.cloneUrl)) },
                text = "Copy clone URL",
                variant = PrimerButtonVariant.Primary,
                icon = Octicons.Copy,
            )
            PrimerButton(
                onClick = { uriHandler.openUri(repository.htmlUrl) },
                text = "Open in browser",
                icon = Octicons.LinkExternal,
            )
        }
    }
}
