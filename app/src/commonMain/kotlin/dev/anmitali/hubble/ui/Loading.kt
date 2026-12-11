package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerSpinner
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

sealed interface LoadState<out T> {
    data object InProgress : LoadState<Nothing>
    data class Done<T>(val value: T) : LoadState<T>
    data class Failed(val message: String) : LoadState<Nothing>
}

class Remote<T> {
    var state by mutableStateOf<LoadState<T>>(LoadState.InProgress)
    var version by mutableStateOf(0)
        private set

    private val mutex = Mutex()

    val value: T? get() = (state as? LoadState.Done)?.value

    suspend fun load(request: suspend () -> T): Unit = mutex.withLock {
        if (state is LoadState.Done) return@withLock
        state = LoadState.InProgress
        state = try {
            LoadState.Done(request())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LoadState.Failed(e.message ?: "Request failed")
        }
    }

    fun reload() {
        state = LoadState.InProgress
        version++
    }
}

@Composable
fun <T> Loading(
    remote: Remote<T>,
    load: suspend () -> T,
    content: @Composable (T) -> Unit,
) {
    LaunchedEffect(remote, remote.version) {
        remote.load(load)
    }

    when (val current = remote.state) {
        LoadState.InProgress -> Box(
            modifier = Modifier.fillMaxWidth().padding(PrimerTheme.spacing.stack.padding.spacious),
            contentAlignment = Alignment.Center,
        ) {
            PrimerSpinner()
        }
        is LoadState.Failed -> Column(
            modifier = Modifier.fillMaxWidth().padding(PrimerTheme.spacing.stack.padding.normal),
            verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
        ) {
            AppText(current.message, color = PrimerTheme.colorScheme.fgColorDanger)
            PrimerButton(onClick = remote::reload, text = "Retry")
        }
        is LoadState.Done -> content(current.value)
    }
}
