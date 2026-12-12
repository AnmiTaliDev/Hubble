package dev.anmitali.hubble

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class HomeTab(val title: String) {
    Home("Home"),
    Repositories("Repositories"),
    Issues("Issues"),
    Search("Search"),
    Profile("Profile"),
    Settings("Settings"),
}

class Navigator {
    var tab by mutableStateOf(HomeTab.Home)
        private set
    var filter by mutableStateOf("")
    var searchInput by mutableStateOf("")
    var searchQuery by mutableStateOf("")
    var filterFocusRequested by mutableStateOf(false)
    var openRepository by mutableStateOf<String?>(null)
        private set
    var branch by mutableStateOf<String?>(null)
        private set
    var directory by mutableStateOf("")
        private set
    var file by mutableStateOf<String?>(null)
        private set

    val canGoBack: Boolean get() = openRepository != null || tab != HomeTab.Home

    fun select(target: HomeTab) {
        tab = target
        open(null)
    }

    fun jumpToRepository() {
        select(HomeTab.Repositories)
        filterFocusRequested = true
    }

    fun open(fullName: String?) {
        openRepository = fullName
        branch = null
        directory = ""
        file = null
    }

    fun selectBranch(name: String) {
        branch = name
        directory = ""
        file = null
    }

    fun openDirectory(path: String) {
        directory = path
        file = null
    }

    fun openFile(path: String) {
        file = path
    }

    fun back() {
        when {
            file != null -> file = null
            directory.isNotEmpty() -> directory = directory.substringBeforeLast('/', "")
            openRepository != null -> open(null)
            else -> select(HomeTab.Home)
        }
    }

    fun reset() {
        select(HomeTab.Home)
        filter = ""
        searchInput = ""
        searchQuery = ""
    }
}
