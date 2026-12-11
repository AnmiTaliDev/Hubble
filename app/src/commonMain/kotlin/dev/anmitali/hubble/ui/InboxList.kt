package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.anmitali.hubble.github.Issue
import dev.anmitali.primercompose.component.PrimerBox
import dev.anmitali.primercompose.component.PrimerDivider

@Composable
fun InboxList(items: List<Issue>, onOpen: (String) -> Unit) {
    if (items.isEmpty()) {
        EmptyMessage("No open issues or pull requests")
        return
    }
    PrimerBox(modifier = Modifier.fillMaxWidth()) {
        items.forEachIndexed { index, item ->
            if (index > 0) PrimerDivider()
            IssueRow(item, onClick = { item.repository?.let { onOpen(it.fullName) } })
        }
    }
}
