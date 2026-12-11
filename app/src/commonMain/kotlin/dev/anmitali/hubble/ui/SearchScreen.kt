package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerTextField
import dev.anmitali.primercompose.icon.Octicons

@Composable
fun SearchScreen(client: GitHubClient, navigator: Navigator) {
    var input by remember { mutableStateOf(navigator.searchQuery) }
    fun submit() {
        navigator.searchQuery = input.trim()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.padding(bottom = PrimerTheme.spacing.stack.padding.normal),
            horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
        ) {
            PrimerTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = "Search repositories",
                leadingIcon = Octicons.Search,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { submit() }),
            )
            PrimerButton(onClick = ::submit, text = "Search")
        }
        val query = navigator.searchQuery
        if (query.isNotEmpty()) {
            Loading(query, { client.searchRepositories(query) }) { repositories ->
                RepositoryList(client, repositories, onOpen = navigator::open)
            }
        }
    }
}
