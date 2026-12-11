package dev.anmitali.hubble.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import dev.anmitali.hubble.github.DeviceCode
import dev.anmitali.hubble.github.GITHUB_CLIENT_ID
import dev.anmitali.hubble.github.awaitAccessToken
import dev.anmitali.hubble.github.requestDeviceCode
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.component.PrimerButton
import dev.anmitali.primercompose.component.PrimerButtonVariant
import dev.anmitali.primercompose.component.PrimerCard
import dev.anmitali.primercompose.component.PrimerIcon
import dev.anmitali.primercompose.component.PrimerSpinner
import dev.anmitali.primercompose.icon.Octicons
import io.ktor.client.HttpClient
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.launch

@Composable
fun SignInScreen(http: HttpClient, onSignedIn: (String) -> Unit) {
    val scope = rememberCoroutineScope()
    val uriHandler = LocalUriHandler.current
    var inProgress by remember { mutableStateOf(false) }
    var code by remember { mutableStateOf<DeviceCode?>(null) }
    var failure by remember { mutableStateOf<String?>(null) }

    fun signIn() {
        inProgress = true
        failure = null
        scope.launch {
            try {
                val deviceCode = requestDeviceCode(http)
                code = deviceCode
                uriHandler.openUri(deviceCode.verificationUri)
                onSignedIn(awaitAccessToken(http, deviceCode))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                failure = e.message ?: "Sign in failed"
                code = null
                inProgress = false
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(PrimerTheme.spacing.stack.padding.spacious),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.normal, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        PrimerIcon(
            Octicons.Telescope,
            contentDescription = null,
            tint = PrimerTheme.colorScheme.fgColorDefault,
            size = 48.dp,
        )
        AppText("Sign in to Hubble", style = PrimerTheme.typography.subtitle)
        MetaText("Unofficial client for GitHub")

        PrimerCard(modifier = Modifier.widthIn(max = 320.dp).fillMaxWidth()) {
            val currentCode = code
            if (currentCode == null) {
                PrimerButton(
                    onClick = ::signIn,
                    text = "Sign in with GitHub",
                    modifier = Modifier.fillMaxWidth(),
                    variant = PrimerButtonVariant.Primary,
                    enabled = !inProgress && GITHUB_CLIENT_ID.isNotEmpty(),
                )
            } else {
                AppText("Enter this code on GitHub")
                SelectionContainer {
                    AppText(currentCode.userCode, style = PrimerTheme.typography.title.large)
                }
                PrimerButton(
                    onClick = { uriHandler.openUri(currentCode.verificationUri) },
                    text = "Open github.com",
                    modifier = Modifier.fillMaxWidth(),
                    icon = Octicons.LinkExternal,
                )
            }

            if (GITHUB_CLIENT_ID.isEmpty()) {
                AppText("GITHUB_CLIENT_ID is not set", color = PrimerTheme.colorScheme.fgColorDanger)
            }
            failure?.let { AppText(it, color = PrimerTheme.colorScheme.fgColorDanger) }
        }

        if (inProgress) PrimerSpinner(size = 24.dp)
    }
}
