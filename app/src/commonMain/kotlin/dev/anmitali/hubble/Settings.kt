package dev.anmitali.hubble

enum class ThemeMode(val title: String) {
    System("System"),
    Light("Light"),
    Dark("Dark"),
}

data class Settings(
    val theme: ThemeMode = ThemeMode.System,
    val reducedMotion: Boolean = false,
    val guideSeen: Boolean = false,
)
