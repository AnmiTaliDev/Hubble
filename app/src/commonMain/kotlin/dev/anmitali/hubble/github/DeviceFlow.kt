package dev.anmitali.hubble.github

import io.ktor.client.HttpClient
import io.ktor.client.request.accept
import io.ktor.client.request.forms.submitForm
import io.ktor.http.ContentType
import io.ktor.http.parameters
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.delay

private const val SLOW_DOWN_SECONDS = 5

suspend fun requestDeviceCode(http: HttpClient): DeviceCode =
    http.submitForm(
        url = "https://github.com/login/device/code",
        formParameters = parameters {
            append("client_id", GITHUB_CLIENT_ID)
            append("scope", GITHUB_SCOPE)
        },
    ) {
        accept(ContentType.Application.Json)
    }.decode()

suspend fun awaitAccessToken(http: HttpClient, code: DeviceCode): String {
    var interval = code.interval
    var waited = 0
    while (true) {
        delay(interval * 1000L)
        waited += interval
        val response: AccessTokenResponse = try {
            http.submitForm(
                url = "https://github.com/login/oauth/access_token",
                formParameters = parameters {
                    append("client_id", GITHUB_CLIENT_ID)
                    append("device_code", code.deviceCode)
                    append("grant_type", "urn:ietf:params:oauth:grant-type:device_code")
                },
            ) {
                accept(ContentType.Application.Json)
            }.decode()
        } catch (e: CancellationException) {
            throw e
        } catch (e: GitHubException) {
            throw e
        } catch (e: Exception) {
            if (waited >= code.expiresIn) throw e
            continue
        }

        response.accessToken?.let { return it }
        when (response.error) {
            "authorization_pending" -> Unit
            "slow_down" -> interval = response.interval ?: (interval + SLOW_DOWN_SECONDS)
            else -> error(response.errorDescription ?: response.error ?: "Sign in failed")
        }
    }
}
