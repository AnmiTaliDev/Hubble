package dev.anmitali.hubble.ui

import androidx.compose.ui.graphics.Color

private val languageColors = mapOf(
    "C" to Color(0xFF555555),
    "C#" to Color(0xFF7355DD),
    "C++" to Color(0xFFF34B7D),
    "CMake" to Color(0xFFDA3434),
    "CSS" to Color(0xFF663399),
    "Dart" to Color(0xFF00B4AB),
    "Dockerfile" to Color(0xFF384D54),
    "Go" to Color(0xFF00ADD8),
    "HTML" to Color(0xFFE34C26),
    "Java" to Color(0xFFB07219),
    "JavaScript" to Color(0xFFF1E05A),
    "Kotlin" to Color(0xFFA97BFF),
    "Lua" to Color(0xFF000080),
    "Makefile" to Color(0xFF427819),
    "Nix" to Color(0xFF7E7EFF),
    "PHP" to Color(0xFF4F5D95),
    "Python" to Color(0xFF3572A5),
    "QML" to Color(0xFF44A51C),
    "Ruby" to Color(0xFF701516),
    "Rust" to Color(0xFFDEA584),
    "Shell" to Color(0xFF89E051),
    "Swift" to Color(0xFFF05138),
    "TypeScript" to Color(0xFF3178C6),
    "Vue" to Color(0xFF41B883),
    "Zig" to Color(0xFFEC915C),
)

fun languageColor(language: String): Color? = languageColors[language]
