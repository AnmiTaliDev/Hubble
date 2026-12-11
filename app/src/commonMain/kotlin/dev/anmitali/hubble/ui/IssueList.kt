package dev.anmitali.hubble.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import dev.anmitali.hubble.github.Issue
import dev.anmitali.hubble.github.IssueLabel
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerBox
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun IssueList(issues: List<Issue>, emptyText: String, onOpen: (String) -> Unit) {
    if (issues.isEmpty()) {
        EmptyMessage(emptyText)
        return
    }
    PrimerBox(modifier = Modifier.fillMaxWidth()) {
        issues.forEachIndexed { index, issue ->
            if (index > 0) PrimerDivider()
            IssueRow(issue, onClick = { onOpen(issue.htmlUrl) })
        }
    }
}

@Composable
fun IssueRow(issue: Issue, onClick: () -> Unit) {
    PrimerActionRow(onClick = onClick) {
        Row(horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm)) {
            val isPullRequest = issue.pullRequest != null
            PrimerIcon(
                if (isPullRequest) Octicons.GitPullRequest else Octicons.IssueOpened,
                contentDescription = if (isPullRequest) "Open pull request" else "Open issue",
                modifier = Modifier.padding(top = PrimerTheme.spacing.space.xs),
                tint = PrimerTheme.colorScheme.fgColorSuccess,
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
            ) {
                AppText(issue.title, style = PrimerTheme.typography.title.small)
                if (issue.labels.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
                        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.xs),
                    ) {
                        issue.labels.forEach { IssueLabelPill(it) }
                    }
                }
                val place = issue.repository?.let { "${it.fullName} " }.orEmpty()
                val author = issue.user?.let { " by ${it.login}" }.orEmpty()
                MetaText("$place#${issue.number} opened ${timeAgo(issue.createdAt)}$author")
            }
            if (issue.comments > 0) IconText(Octicons.Comment, issue.comments.toString())
        }
    }
}

@Composable
private fun IssueLabelPill(label: IssueLabel) {
    val background = Color(0xFF000000 or label.color.toLong(16))
    val foreground = if (background.luminance() > 0.3f) Color.Black else Color.White
    AppText(
        text = label.name,
        modifier = Modifier
            .background(background, RoundedCornerShape(PrimerTheme.radius.full))
            .padding(horizontal = PrimerTheme.spacing.space.sm, vertical = PrimerTheme.spacing.space.xxs),
        style = PrimerTheme.typography.caption,
        color = foreground,
    )
}
