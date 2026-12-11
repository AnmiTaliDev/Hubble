package dev.anmitali.hubble.github

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.readRawBytes
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode

private const val API_URL = "https://api.github.com"
private const val PAGE_SIZE = 50

class GitHubClient(
    private val http: HttpClient,
    private val token: String,
    private val onUnauthorized: () -> Unit,
) {
    suspend fun currentUser(): User = request("/user").decode()

    suspend fun ownRepositories(): List<Repository> =
        request("/user/repos", mapOf("sort" to "updated")).decode()

    suspend fun searchRepositories(query: String): List<Repository> =
        request("/search/repositories", mapOf("q" to query)).decode<RepositorySearch>().items

    suspend fun repository(fullName: String): Repository = request("/repos/$fullName").decode()

    suspend fun readme(fullName: String): String? {
        val response = request("/repos/$fullName/readme", accept = "application/vnd.github.raw+json")
        if (response.status == HttpStatusCode.NotFound) return null
        return response.successText()
    }

    suspend fun openIssues(fullName: String): List<Issue> =
        request("/repos/$fullName/issues", mapOf("state" to "open"))
            .decode<List<Issue>>()
            .filter { it.pullRequest == null }

    suspend fun image(url: String): ByteArray = http.get(url).readRawBytes()

    private suspend fun request(
        path: String,
        query: Map<String, String> = emptyMap(),
        accept: String = "application/vnd.github+json",
    ): HttpResponse {
        val response = http.get(API_URL + path) {
            header(HttpHeaders.Authorization, "Bearer $token")
            header(HttpHeaders.Accept, accept)
            header(HttpHeaders.UserAgent, "Hubble")
            header("X-GitHub-Api-Version", "2022-11-28")
            parameter("per_page", PAGE_SIZE)
            query.forEach { (name, value) -> parameter(name, value) }
        }
        if (response.status == HttpStatusCode.Unauthorized) onUnauthorized()
        return response
    }
}
