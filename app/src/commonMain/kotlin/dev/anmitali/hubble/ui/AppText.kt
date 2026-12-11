package dev.anmitali.hubble.ui

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = PrimerTheme.typography.body.medium,
    color: Color = PrimerTheme.colorScheme.fgColorDefault,
) {
    BasicText(text = text, modifier = modifier, style = style.copy(color = color))
}
