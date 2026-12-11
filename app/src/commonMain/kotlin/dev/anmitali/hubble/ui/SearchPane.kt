package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import dev.anmitali.hubble.Navigator
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.hubble.github.Repository
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerDivider
import dev.anmitali.primercompose.component.PrimerTextField
import dev.anmitali.primercompose.icon.Octicons
import kotlinx.coroutines.delay

private const val TYPING_PAUSE_MILLIS = 600L

@Composable
fun SearchPane(
    client: GitHubClient,
    navigator: Navigator,
    results: Remote<List<Repository>>,
    listState: LazyListState,
) {
    fun submit() {
        navigator.searchQuery = navigator.searchInput.trim()
    }
    LaunchedEffect(navigator.searchInput) {
        delay(TYPING_PAUSE_MILLIS)
        submit()
    }

    PrimerTextField(
        value = navigator.searchInput,
        onValueChange = { navigator.searchInput = it },
        modifier = Modifier.fillMaxWidth().padding(PrimerTheme.spacing.space.sm),
        placeholder = "Search GitHub repositories",
        leadingIcon = Octicons.Search,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { submit() }),
    )
    PrimerDivider()
    val query = navigator.searchQuery
    if (query.isNotEmpty()) {
        Loading(results, { client.searchRepositories(query) }) { repositories ->
            RepositoryList(repositories, listState, navigator.openRepository, showOwner = true, onOpen = navigator::open)
        }
    }
}
