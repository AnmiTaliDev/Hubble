package dev.anmitali.hubble.github

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class User(
    val login: String,
    val name: String? = null,
    val bio: String? = null,
    @SerialName("avatar_url") val avatarUrl: String,
    @SerialName("public_repos") val publicRepos: Int = 0,
    val followers: Int = 0,
    val following: Int = 0,
)

@Serializable
data class Owner(
    val login: String,
    @SerialName("avatar_url") val avatarUrl: String,
)

@Serializable
data class Repository(
    @SerialName("full_name") val fullName: String,
    val name: String,
    val owner: Owner,
    val description: String? = null,
    val language: String? = null,
    val private: Boolean = false,
    @SerialName("stargazers_count") val stars: Int = 0,
    @SerialName("forks_count") val forks: Int = 0,
    @SerialName("html_url") val htmlUrl: String,
    @SerialName("updated_at") val updatedAt: String,
    @SerialName("pushed_at") val pushedAt: String? = null,
    @SerialName("default_branch") val defaultBranch: String,
    @SerialName("clone_url") val cloneUrl: String,
)

@Serializable
data class RepositorySearch(
    val items: List<Repository>,
)

@Serializable
data class Issue(
    val number: Int,
    val title: String,
    val user: Owner? = null,
    @SerialName("html_url") val htmlUrl: String,
    @SerialName("pull_request") val pullRequest: JsonElement? = null,
    @SerialName("created_at") val createdAt: String,
    val comments: Int = 0,
    val labels: List<IssueLabel> = emptyList(),
    val repository: RepositoryName? = null,
)

@Serializable
data class RepositoryName(
    @SerialName("full_name") val fullName: String,
)

@Serializable
data class IssueLabel(
    val name: String,
    val color: String,
)

@Serializable
data class DeviceCode(
    @SerialName("device_code") val deviceCode: String,
    @SerialName("user_code") val userCode: String,
    @SerialName("verification_uri") val verificationUri: String,
    @SerialName("expires_in") val expiresIn: Int,
    val interval: Int,
)

@Serializable
data class AccessTokenResponse(
    @SerialName("access_token") val accessToken: String? = null,
    val error: String? = null,
    @SerialName("error_description") val errorDescription: String? = null,
    val interval: Int? = null,
)

@Serializable
data class ContentEntry(
    val name: String,
    val path: String,
    val type: String,
    val size: Long = 0,
) {
    val isDirectory: Boolean get() = type == "dir"
}

@Serializable
data class Branch(
    val name: String,
)

@Serializable
data class Commit(
    val sha: String,
    val commit: CommitDetails,
)

@Serializable
data class CommitDetails(
    val message: String,
    val author: CommitAuthor,
)

@Serializable
data class CommitAuthor(
    val name: String,
    val date: String,
)

@Serializable
data class Release(
    @SerialName("tag_name") val tagName: String,
    val name: String? = null,
    val prerelease: Boolean = false,
    @SerialName("published_at") val publishedAt: String? = null,
    @SerialName("html_url") val htmlUrl: String,
)
