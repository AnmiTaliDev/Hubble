package dev.anmitali.hubble.github

import kotlinx.serialization.Serializable

const val PINNED_QUERY =
    """{"query":"{viewer{pinnedItems(first:6,types:REPOSITORY){nodes{... on Repository{nameWithOwner name description stargazerCount primaryLanguage{name}}}}}}"}"""

@Serializable
data class PinnedResponse(val data: PinnedData? = null)

@Serializable
data class PinnedData(val viewer: PinnedViewer)

@Serializable
data class PinnedViewer(val pinnedItems: PinnedItems)

@Serializable
data class PinnedItems(val nodes: List<PinnedRepository>)

@Serializable
data class PinnedRepository(
    val nameWithOwner: String,
    val name: String,
    val description: String? = null,
    val stargazerCount: Int = 0,
    val primaryLanguage: PinnedLanguage? = null,
)

@Serializable
data class PinnedLanguage(val name: String)
