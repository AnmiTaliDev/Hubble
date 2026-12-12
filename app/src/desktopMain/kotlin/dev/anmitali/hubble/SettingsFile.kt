package dev.anmitali.hubble

import java.nio.file.Path
import java.util.Properties
import kotlin.io.path.createDirectories
import kotlin.io.path.exists
import kotlin.io.path.reader
import kotlin.io.path.writer

private val settingsPath: Path = Path.of(System.getProperty("user.home"), ".config", "hubble", "settings.properties")

fun readSettings(): Settings {
    if (!settingsPath.exists()) return Settings()
    val properties = Properties().apply { settingsPath.reader().use(::load) }
    return Settings(
        theme = ThemeMode.entries.firstOrNull { it.name == properties.getProperty("theme") } ?: ThemeMode.System,
        reducedMotion = properties.getProperty("reducedMotion") == "true",
        guideSeen = properties.getProperty("guideSeen") == "true",
    )
}

fun writeSettings(settings: Settings) {
    val properties = Properties().apply {
        setProperty("theme", settings.theme.name)
        setProperty("reducedMotion", settings.reducedMotion.toString())
        setProperty("guideSeen", settings.guideSeen.toString())
    }
    settingsPath.parent.createDirectories()
    settingsPath.writer().use { properties.store(it, null) }
}
