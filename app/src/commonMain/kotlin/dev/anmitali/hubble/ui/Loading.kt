package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerSpinner
import kotlin.coroutines.cancellation.CancellationException

private sealed interface LoadState<out T> {
    data object InProgress : LoadState<Nothing>
    data class Done<T>(val value: T) : LoadState<T>
    data class Failed(val message: String) : LoadState<Nothing>
}

@Composable
fun <T> Loading(
    requestKey: Any,
    load: suspend () -> T,
    content: @Composable (T) -> Unit,
) {
    key(requestKey) {
        var attempt by remember { mutableStateOf(0) }
        var state by remember { mutableStateOf<LoadState<T>>(LoadState.InProgress) }

        LaunchedEffect(attempt) {
            state = LoadState.InProgress
            state = try {
                LoadState.Done(load())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                LoadState.Failed(e.message ?: "Request failed")
            }
        }

        when (val current = state) {
            LoadState.InProgress -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                PrimerSpinner()
            }
            is LoadState.Failed -> Column(
                modifier = Modifier.fillMaxSize().padding(PrimerTheme.spacing.stack.padding.normal),
                verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
            ) {
                AppText(current.message, color = PrimerTheme.colorScheme.fgColorDanger)
                PrimerButton(onClick = { attempt++ }, text = "Retry")
            }
            is LoadState.Done -> content(current.value)
        }
    }
}
