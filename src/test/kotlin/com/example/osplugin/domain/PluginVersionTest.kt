package com.example.osplugin.domain

import com.example.osplugin.domain.model.OS
import com.example.osplugin.domain.model.PluginVersion
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse


class PluginVersionTest {

    @Test
    fun `supports() should return true when OS is supported`() {
        val version = PluginVersion("1.0.0", setOf(OS.WINDOWS,OS.MAC))
        assertTrue(version.supports(OS.WINDOWS))
        assertFalse(version.supports(OS.LINUX))
    }

    @Test
    fun `compareTo() should order by version descending`() {
        val v1 = PluginVersion("1.0.0", setOf(OS.WINDOWS,OS.MAC))
        val v2 = PluginVersion("1.1.0", setOf(OS.MAC))
        val v3 = PluginVersion("2.0.0", setOf(OS.WINDOWS,OS.MAC))

        val sortedVersions = sortedSetOf(v1, v2, v3)

        val versions = sortedVersions.map { it.version }
        assertEquals(listOf("2.0.0","1.1.0","1.0.0"), versions)
    }

    @Test
    fun `compareTo() should handle different length versions correctly`() {
        val v1 = PluginVersion("1.0")
        val v2 = PluginVersion("1.0.1")
        val v3 = PluginVersion("1.0.0.1")

        val sorted = sortedSetOf(v1, v2, v3)

        val versions = sorted.map { it.version }
        assertEquals(listOf("1.0.1", "1.0.0.1", "1.0"), versions)
    }

    @Test
    fun `compareTo() should treat same versions equal`() {
        val v1 = PluginVersion("1.0.0")
        val v2 = PluginVersion("1.0.0")

        assertEquals(0,v1.compareTo(v2))
    }
}