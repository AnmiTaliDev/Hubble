package dev.anmitali.hubble

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class HomeTab(val title: String) {
    Repositories("Repositories"),
    Search("Search"),
    Profile("Profile"),
}

class Navigator {
    var tab by mutableStateOf(HomeTab.Repositories)
        private set
    var filter by mutableStateOf("")
    var searchInput by mutableStateOf("")
    var searchQuery by mutableStateOf("")
    var openRepository by mutableStateOf<String?>(null)
        private set

    val canGoBack: Boolean get() = openRepository != null

    fun select(target: HomeTab) {
        tab = target
        openRepository = null
    }

    fun open(fullName: String) {
        openRepository = fullName
    }

    fun back() {
        openRepository = null
    }

    fun reset() {
        tab = HomeTab.Repositories
        filter = ""
        searchInput = ""
        searchQuery = ""
        openRepository = null
    }
}
