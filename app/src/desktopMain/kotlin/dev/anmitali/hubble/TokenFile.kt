package dev.anmitali.hubble

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.attribute.PosixFilePermissions
import kotlin.io.path.createDirectories
import kotlin.io.path.deleteIfExists
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.io.path.writeText

private val tokenPath: Path = Path.of(System.getProperty("user.home"), ".config", "hubble", "token")

fun readToken(): String? = if (tokenPath.exists()) tokenPath.readText() else null

fun writeToken(token: String?) {
    tokenPath.deleteIfExists()
    if (token == null) return
    tokenPath.parent.createDirectories()
    if ("posix" in tokenPath.fileSystem.supportedFileAttributeViews()) {
        Files.createFile(tokenPath, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")))
    }
    tokenPath.writeText(token)
}
