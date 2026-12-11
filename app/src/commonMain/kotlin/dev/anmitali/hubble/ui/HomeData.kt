package dev.anmitali.hubble.ui

import dev.anmitali.hubble.github.Issue
import dev.anmitali.hubble.github.PinnedRepository
import dev.anmitali.hubble.github.Repository
import dev.anmitali.hubble.github.User

class HomeData {
    val profile = Remote<User>()
    val inbox = Remote<List<Issue>>()
    val pinned = Remote<List<PinnedRepository>>()
    val own = Remote<List<Repository>>()
}
