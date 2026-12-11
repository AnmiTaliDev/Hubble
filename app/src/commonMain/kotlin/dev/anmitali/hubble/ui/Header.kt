package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerDivider

@Composable
fun Header(
    navigation: @Composable () -> Unit = {},
    content: @Composable RowScope.() -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth().background(PrimerTheme.colorScheme.bgColorInset)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(PrimerTheme.spacing.stack.padding.normal),
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.md),
            verticalAlignment = Alignment.CenterVertically,
            content = content,
        )
        navigation()
        PrimerDivider()
    }
}
