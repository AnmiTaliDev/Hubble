package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.github.Branch
import dev.anmitali.hubble.github.Commit
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerActionRow
import dev.anmitali.primercompose.component.PrimerBox
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun BranchBar(
    client: GitHubClient,
    fullName: String,
    branch: String,
    commit: Remote<Commit?>,
    onSelect: (String) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val branches = remember { Remote<List<Branch>>() }

    Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed)) {
        PrimerButton(onClick = { expanded = !expanded }, text = branch, icon = Octicons.GitBranch)
        if (expanded) {
            Loading(branches, { client.branches(fullName) }) { all ->
                PrimerBox(modifier = Modifier.fillMaxWidth()) {
                    all.forEach { entry ->
                        PrimerActionRow(
                            onClick = {
                                expanded = false
                                onSelect(entry.name)
                            },
                            selected = entry.name == branch,
                        ) {
                            AppText(entry.name)
                        }
                    }
                }
            }
        }
        Loading(commit, { client.latestCommit(fullName, branch) }) { latest ->
            if (latest != null) {
                val message = latest.commit.message.lineSequence().first()
                MetaText("$message · ${latest.commit.author.name} · ${timeAgo(latest.commit.author.date)}")
            }
        }
    }
}
