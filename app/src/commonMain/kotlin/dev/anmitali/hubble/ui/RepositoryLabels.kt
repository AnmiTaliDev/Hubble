package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerLabel

@Composable
fun RepositoryLabels(repository: Repository) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
    ) {
        if (repository.private) PrimerLabel("Private")
        repository.language?.let { PrimerLabel(it) }
        PrimerLabel("Stars: ${repository.stars}")
        PrimerLabel("Forks: ${repository.forks}")
    }
}
