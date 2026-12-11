package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.Commit
import dev.anmitali.hubble.github.ContentEntry
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme

private const val MAX_FILE_SIZE = 500_000L

@Composable
fun CodeTab(client: GitHubClient, navigator: Navigator, repository: Repository) {
    val name = repository.fullName
    val branch = navigator.branch ?: repository.defaultBranch
    val directory = navigator.directory
    val file = navigator.file
    val commit = remember(branch) { Remote<Commit?>() }
    val entries = remember(branch, directory) { Remote<List<ContentEntry>>() }

    Column(verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal)) {
        BranchBar(client, name, branch, commit, onSelect = navigator::selectBranch)
        if (directory.isNotEmpty() || file != null) {
            Breadcrumbs(repository.name, file ?: directory, onOpen = navigator::openDirectory)
        }
        if (file != null) {
            val size = entries.value?.firstOrNull { it.path == file }?.size ?: 0
            if (size > MAX_FILE_SIZE) {
                EmptyMessage("The file is too large to show here")
            } else {
                val content = remember(branch, file) { Remote<String>() }
                Loading(content, { client.file(name, file, branch) }) { FileView(file, it) }
            }
        } else {
            Loading(entries, { client.directory(name, directory, branch) }) {
                FileList(it, onOpenDirectory = navigator::openDirectory, onOpenFile = navigator::openFile)
            }
            if (directory.isEmpty()) {
                val readme = remember(branch) { Remote<String?>() }
                Loading(readme, { client.readme(name, branch) }) { Readme(it) }
            }
        }
    }
}
