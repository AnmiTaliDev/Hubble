package dev.anmitali.hubble.github

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.readRawBytes
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.content.TextContent
import io.ktor.http.encodeURLPath

private const val API_URL = "https://api.github.com"
private const val PAGE_SIZE = 50
private const val RAW_CONTENT = "application/vnd.github.raw+json"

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

    suspend fun readme(fullName: String, branch: String): String? {
        val response = request("/repos/$fullName/readme", mapOf("ref" to branch), RAW_CONTENT)
        if (response.status == HttpStatusCode.NotFound) return null
        return response.successText()
    }

    suspend fun inbox(): List<Issue> =
        request("/issues", mapOf("filter" to "all", "state" to "open", "sort" to "updated")).decode()

    suspend fun openItems(fullName: String): List<Issue> =
        request("/repos/$fullName/issues", mapOf("state" to "open")).decode()

    suspend fun directory(fullName: String, path: String, branch: String): List<ContentEntry> {
        val response = request("/repos/$fullName/contents/${path.encodeURLPath()}", mapOf("ref" to branch))
        if (response.status == HttpStatusCode.NotFound && path.isEmpty()) return emptyList()
        return response.decode<List<ContentEntry>>().sortedWith(compareBy({ !it.isDirectory }, { it.name.lowercase() }))
    }

    suspend fun file(fullName: String, path: String, branch: String): String =
        request("/repos/$fullName/contents/${path.encodeURLPath()}", mapOf("ref" to branch), RAW_CONTENT)
            .successText()

    suspend fun branches(fullName: String): List<Branch> = request("/repos/$fullName/branches").decode()

    suspend fun latestCommit(fullName: String, branch: String): Commit? {
        val response = request("/repos/$fullName/commits", mapOf("sha" to branch))
        if (response.status == HttpStatusCode.Conflict) return null
        return response.decode<List<Commit>>().firstOrNull()
    }

    suspend fun releases(fullName: String): List<Release> = request("/repos/$fullName/releases").decode()

    suspend fun pinnedRepositories(): List<PinnedRepository> {
        val response: PinnedResponse = http.post("$API_URL/graphql") {
            header(HttpHeaders.Authorization, "Bearer $token")
            header(HttpHeaders.UserAgent, "Hubble")
            setBody(TextContent(PINNED_QUERY, ContentType.Application.Json))
        }.also { if (it.status == HttpStatusCode.Unauthorized) onUnauthorized() }.decode()
        return requireNotNull(response.data) { "GitHub did not return pinned repositories" }.viewer.pinnedItems.nodes
    }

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
