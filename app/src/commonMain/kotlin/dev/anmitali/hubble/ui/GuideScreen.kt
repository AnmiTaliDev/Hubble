package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.icon.Octicons

private class GuideStep(val icon: ImageVector, val title: String, val text: String)

private val guideSteps = listOf(
    GuideStep(
        Octicons.Home,
        "Start with what matters",
        "Home shows the issues and pull requests that involve you, your pinned repositories and recent pushes.",
    ),
    GuideStep(
        Octicons.Repo,
        "Look inside any repository",
        "Browse files and branches, read the README, and check issues, pull requests and releases.",
    ),
    GuideStep(
        Octicons.Person,
        "Sign in with a short code",
        "Hubble shows a code and opens github.com. You enter it there, and your password never reaches the app.",
    ),
)

@Composable
fun GuideScreen(onFinish: () -> Unit) {
    var index by remember { mutableStateOf(0) }
    val step = guideSteps[index]
    val last = index == guideSteps.lastIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(PrimerTheme.spacing.stack.padding.spacious),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.spacious, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.widthIn(max = 380.dp).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier.size(72.dp).background(PrimerTheme.colorScheme.bgColorNeutralMuted, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                PrimerIcon(step.icon, contentDescription = null, tint = PrimerTheme.colorScheme.fgColorDefault, size = 32.dp)
            }
            AppText(step.title, style = PrimerTheme.typography.title.medium.copy(textAlign = TextAlign.Center))
            AppText(
                text = step.text,
                style = PrimerTheme.typography.body.large.copy(textAlign = TextAlign.Center),
                color = PrimerTheme.colorScheme.fgColorMuted,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm)) {
                guideSteps.indices.forEach { dot ->
                    val color = if (dot == index) {
                        PrimerTheme.colorScheme.fgColorDefault
                    } else {
                        PrimerTheme.colorScheme.borderColorDefault
                    }
                    Box(Modifier.size(8.dp).background(color, CircleShape))
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm)) {
                if (!last) PrimerButton(onClick = onFinish, text = "Skip")
                PrimerButton(
                    onClick = { if (last) onFinish() else index++ },
                    text = if (last) "Continue to sign in" else "Next",
                    variant = PrimerButtonVariant.Primary,
                )
            }
        }
    }
}
