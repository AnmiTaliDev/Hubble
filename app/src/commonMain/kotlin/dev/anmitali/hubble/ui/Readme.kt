package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDecoration
import com.mikepenz.markdown.compose.Markdown
import com.mikepenz.markdown.model.DefaultMarkdownColors
import com.mikepenz.markdown.model.DefaultMarkdownTypography
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerBox

private val linkedImage = Regex("""\[!\[([^\]]*)]\([^)]*\)]\(([^)]*)\)""")
private val image = Regex("""!\[([^\]]*)]\(""")

private fun imagesToLinks(markdown: String): String =
    markdown.replace(linkedImage, "[$1]($2)").replace(image, "[$1](")

@Composable
fun Readme(content: String?) {
    if (content == null) {
        EmptyMessage("No README")
        return
    }
    val text = remember(content) { imagesToLinks(content) }
    PrimerBox(modifier = Modifier.fillMaxWidth()) {
        SelectionContainer {
            Markdown(
                content = text,
                colors = markdownColors(),
                typography = markdownTypography(),
                modifier = Modifier.fillMaxWidth().padding(PrimerTheme.spacing.stack.padding.normal),
            )
        }
    }
}

@Composable
private fun markdownColors() = DefaultMarkdownColors(
    text = PrimerTheme.colorScheme.fgColorDefault,
    codeBackground = PrimerTheme.colorScheme.bgColorMuted,
    inlineCodeBackground = PrimerTheme.colorScheme.bgColorNeutralMuted,
    dividerColor = PrimerTheme.colorScheme.borderColorDefault,
    tableBackground = PrimerTheme.colorScheme.bgColorMuted,
)

@Composable
private fun markdownTypography(): DefaultMarkdownTypography {
    val typography = PrimerTheme.typography
    val color = PrimerTheme.colorScheme.fgColorDefault
    val body = typography.body.medium.copy(color = color)
    val code = typography.body.small.copy(color = color, fontFamily = FontFamily.Monospace)
    return DefaultMarkdownTypography(
        h1 = typography.title.large.copy(color = color),
        h2 = typography.title.medium.copy(color = color),
        h3 = typography.title.small.copy(color = color),
        h4 = typography.title.small.copy(color = color),
        h5 = typography.title.small.copy(color = color),
        h6 = typography.title.small.copy(color = PrimerTheme.colorScheme.fgColorMuted),
        text = body,
        code = code,
        inlineCode = code,
        quote = body.copy(color = PrimerTheme.colorScheme.fgColorMuted),
        paragraph = body,
        ordered = body,
        bullet = body,
        list = body,
        textLink = TextLinkStyles(
            style = SpanStyle(color = PrimerTheme.colorScheme.fgColorAccent, textDecoration = TextDecoration.Underline),
        ),
        table = body,
    )
}
