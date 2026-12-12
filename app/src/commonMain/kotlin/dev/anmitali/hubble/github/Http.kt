package dev.anmitali.hubble.github

import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.client.statement.request
import io.ktor.http.isSuccess
import kotlinx.serialization.json.Json

class GitHubException(val status: Int, message: String) : Exception(message)

val githubJson = Json { ignoreUnknownKeys = true }

suspend fun HttpResponse.successText(): String {
    val text = bodyAsText()
    if (!status.isSuccess()) {
        throw GitHubException(status.value, "GitHub returned ${status.value} ${status.description} for ${request.url.encodedPath}")
    }
    return text
}

suspend inline fun <reified T> HttpResponse.decode(): T = githubJson.decodeFromString<T>(successText())
