package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.anmitali.primercompose.PrimerTheme

private val tileColors = listOf(
    Color(0xFF8250DF),
    Color(0xFFBC4C00),
    Color(0xFF0969DA),
    Color(0xFFBF3989),
    Color(0xFF1A7F37),
    Color(0xFF59636E),
)

@Composable
fun LetterTile(name: String, size: Dp = 30.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .background(tileColors[name.hashCode().mod(tileColors.size)], RoundedCornerShape(PrimerTheme.radius.default)),
        contentAlignment = Alignment.Center,
    ) {
        AppText(name.take(1).uppercase(), style = PrimerTheme.typography.title.small, color = Color.White)
    }
}
