package dev.anmitali.hubble.ui

import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
fun timeAgo(timestamp: String): String {
    val elapsed = Clock.System.now() - Instant.parse(timestamp)
    return when {
        elapsed < 1.minutes -> "just now"
        elapsed < 1.hours -> ago(elapsed.inWholeMinutes, "minute")
        elapsed < 1.days -> ago(elapsed.inWholeHours, "hour")
        elapsed < 30.days -> ago(elapsed.inWholeDays, "day")
        elapsed < 365.days -> ago(elapsed.inWholeDays / 30, "month")
        else -> ago(elapsed.inWholeDays / 365, "year")
    }
}

private fun ago(amount: Long, unit: String): String = if (amount == 1L) "1 $unit ago" else "$amount ${unit}s ago"
