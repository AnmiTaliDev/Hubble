package dev.anmitali.hubble.ui

import androidx.compose.ui.graphics.vector.ImageVector
import dev.anmitali.hubble.HomeTab
import dev.anmitali.primercompose.icon.Octicons

fun HomeTab.icon(): ImageVector = when (this) {
    HomeTab.Repositories -> Octicons.Repo
    HomeTab.Search -> Octicons.Search
    HomeTab.Profile -> Octicons.Person
}
