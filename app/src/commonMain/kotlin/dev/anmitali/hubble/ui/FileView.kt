package dev.anmitali.hubble.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerBox

@Composable
fun FileView(path: String, content: String) {
    if ('\u0000' in content) {
        EmptyMessage("Binary file")
        return
    }
    if (path.endsWith(".md", ignoreCase = true)) {
        Readme(content)
        return
    }
    PrimerBox(modifier = Modifier.fillMaxWidth()) {
        SelectionContainer {
            AppText(
                text = content,
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(PrimerTheme.spacing.stack.padding.normal),
                style = PrimerTheme.typography.body.small.copy(fontFamily = FontFamily.Monospace),
            )
        }
    }
}
