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
    val owner: Owner,
    val description: String? = null,
    val language: String? = null,
    val private: Boolean = false,
    @SerialName("stargazers_count") val stars: Int = 0,
    @SerialName("forks_count") val forks: Int = 0,
    @SerialName("html_url") val htmlUrl: String,
    @SerialName("updated_at") val updatedAt: String,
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
    val interval: Int,
)

@Serializable
data class AccessTokenResponse(
    @SerialName("access_token") val accessToken: String? = null,
    val error: String? = null,
    @SerialName("error_description") val errorDescription: String? = null,
    val interval: Int? = null,
)
