package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import dev.anmitali.hubble.Settings
import dev.anmitali.hubble.ThemeMode
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerBox
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.component.PrimerToggleSwitch
import dev.anmitali.primercompose.icon.Octicons

private const val SOURCE_URL = "https://github.com/AnmiTaliDev/Hubble"

@Composable
fun SettingsScreen(settings: Settings, onChange: (Settings) -> Unit) {
    val uriHandler = LocalUriHandler.current
    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.spacious),
    ) {
        AppText("Settings", style = PrimerTheme.typography.title.medium)

        Section("Appearance") {
            ThemeMode.entries.forEachIndexed { index, mode ->
                if (index > 0) PrimerDivider()
                PrimerActionRow(onClick = { onChange(settings.copy(theme = mode)) }, selected = mode == settings.theme) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AppText(mode.title, modifier = Modifier.weight(1f))
                        if (mode == settings.theme) PrimerIcon(Octicons.Check, contentDescription = "Selected")
                    }
                }
            }
        }

        Section("Motion") {
            Row(
                modifier = Modifier.padding(PrimerTheme.spacing.stack.padding.normal),
                horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.md),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    AppText("Reduce motion")
                    MetaText("Turn off animations such as color transitions and spinners.")
                }
                PrimerToggleSwitch(
                    checked = settings.reducedMotion,
                    onCheckedChange = { onChange(settings.copy(reducedMotion = it)) },
                )
            }
        }

        Section("About") {
            Column(
                modifier = Modifier.padding(PrimerTheme.spacing.stack.padding.normal),
                verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
            ) {
                MetaText("Unofficial GitHub client. Not affiliated with GitHub, Inc.")
                PrimerButton(
                    onClick = { uriHandler.openUri(SOURCE_URL) },
                    text = "Source code",
                    icon = Octicons.LinkExternal,
                )
            }
        }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
        AppText(title, style = PrimerTheme.typography.title.small)
        PrimerBox(modifier = Modifier.fillMaxWidth()) { content() }
    }
}
