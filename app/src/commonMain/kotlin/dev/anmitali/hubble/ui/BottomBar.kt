package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.HomeTab
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerIcon

@Composable
fun BottomBar(selected: HomeTab, onSelect: (HomeTab) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().background(PrimerTheme.colorScheme.bgColorInset)) {
        PrimerDivider()
        Row(modifier = Modifier.fillMaxWidth()) {
            listOf(HomeTab.Home, HomeTab.Repositories, HomeTab.Search).forEach { tab ->
                val color = if (tab == selected) {
                    PrimerTheme.colorScheme.fgColorAccent
                } else {
                    PrimerTheme.colorScheme.fgColorMuted
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .selectable(selected = tab == selected, role = Role.Tab, onClick = { onSelect(tab) })
                        .padding(vertical = PrimerTheme.spacing.space.sm),
                    verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    PrimerIcon(tab.icon(), contentDescription = null, tint = color, size = 20.dp)
                    AppText(tab.title, style = PrimerTheme.typography.caption, color = color)
                }
            }
        }
    }
}
