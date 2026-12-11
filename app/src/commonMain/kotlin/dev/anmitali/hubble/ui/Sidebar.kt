package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.HomeTab
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.component.PrimerNavListItem
import dev.anmitali.primercompose.icon.Octicons

private val SIDEBAR_WIDTH = 208.dp

@Composable
fun Sidebar(selected: HomeTab, login: String?, issueCount: Int?, onSelect: (HomeTab) -> Unit) {
    Column(
        modifier = Modifier
            .width(SIDEBAR_WIDTH)
            .fillMaxHeight()
            .background(PrimerTheme.colorScheme.bgColorInset)
            .padding(PrimerTheme.spacing.space.sm),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
    ) {
        Row(
            modifier = Modifier.padding(PrimerTheme.spacing.space.md),
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PrimerIcon(
                Octicons.Telescope,
                contentDescription = null,
                tint = PrimerTheme.colorScheme.fgColorDefault,
                size = 24.dp,
            )
            AppText("Hubble", style = PrimerTheme.typography.title.small)
        }
        HomeTab.entries.forEach { tab ->
            if (tab == HomeTab.Profile) Spacer(Modifier.weight(1f))
            PrimerNavListItem(
                title = if (tab == HomeTab.Profile) login ?: tab.title else tab.title,
                icon = tab.icon(),
                selected = tab == selected,
                onClick = { onSelect(tab) },
                count = if (tab == HomeTab.Issues) issueCount else null,
            )
        }
    }
}
