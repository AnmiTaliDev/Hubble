package dev.anmitali.hubble.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.decodeToImageBitmap
import androidx.compose.ui.unit.Dp
import dev.anmitali.hubble.github.GitHubClient
import dev.anmitali.primercompose.component.PrimerAvatar
import kotlin.coroutines.cancellation.CancellationException

@Composable
fun RemoteAvatar(client: GitHubClient, url: String, login: String, size: Dp) {
    val image by produceState<ImageBitmap?>(null, url) {
        value = try {
            client.image(url).decodeToImageBitmap()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        }
    }
    PrimerAvatar(image = image, contentDescription = login, size = size)
}
