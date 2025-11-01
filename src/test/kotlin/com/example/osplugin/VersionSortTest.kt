package com.example.osplugin

import com.example.osplugin.domain.model.PluginVersion
import org.junit.jupiter.api.Test

class VersionSortTest {

    @Test
    fun `check sortedSet order`() {
        val set = sortedSetOf(
            PluginVersion("1.0.0"),
            PluginVersion("1.1.0")
        )

        println(set.map { it.version })  // should show [1.1.0, 1.0.0] if descending
    }
}
