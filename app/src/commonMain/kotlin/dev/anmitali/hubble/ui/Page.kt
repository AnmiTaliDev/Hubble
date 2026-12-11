package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.anmitali.primercompose.PrimerTheme

private val PAGE_WIDTH = 960.dp

@Composable
fun Page(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
        Box(
            modifier = Modifier
                .widthIn(max = PAGE_WIDTH)
                .fillMaxWidth()
                .padding(PrimerTheme.spacing.stack.padding.normal),
        ) {
            content()
        }
    }
}
