package dev.anmitali.hubble

import java.nio.file.Path
import kotlin.io.path.createDirectories
import kotlin.io.path.createFile
import kotlin.io.path.exists

private val guidePath: Path = Path.of(System.getProperty("user.home"), ".config", "hubble", "guide-seen")

fun readGuideSeen(): Boolean = guidePath.exists()

fun writeGuideSeen() {
    guidePath.parent.createDirectories()
    if (!guidePath.exists()) guidePath.createFile()
}
