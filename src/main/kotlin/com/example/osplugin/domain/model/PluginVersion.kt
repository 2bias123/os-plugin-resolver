package com.example.osplugin.domain.model

// The plugin versions follow this pattern: major.minor.patch = xxx.xxx.xxx
data class PluginVersion(
    val version: String,
    val supportedOS: Set<OS> = OS.entries.toSet(),
    val supportedArchitecture: Set<Architecture> = Architecture.entries.toSet()
): Comparable<PluginVersion> {

    fun supports(os: OS, arch: Architecture): Boolean {
        return os in supportedOS && arch in supportedArchitecture
    }

    override fun compareTo(other: PluginVersion): Int {
        val thisParts = version.split(".").map { it.toInt() }
        val otherParts = other.version.split(".").map { it.toInt() }

        for (i in 0 until minOf(thisParts.size, otherParts.size)) {
            val diff = thisParts[i] - otherParts[i]
            if (diff != 0) return -diff
        }
        // If all parts are equal, shorter version is considered older
        return -(thisParts.size - otherParts.size)
    }

}

