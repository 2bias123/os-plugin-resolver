package com.example.osplugin.application.usecase

import com.example.osplugin.domain.model.Architecture
import org.junit.jupiter.api.extension.ExtendWith
import com.example.osplugin.domain.model.OS
import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.model.PluginVersion
import com.example.osplugin.domain.repository.PluginRepository
import io.mockk.every
import io.mockk.junit5.MockKExtension
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test



@ExtendWith(MockKExtension::class)
class ResolverPluginVersionUseCaseTest {

    private val pluginRepository = mockk<PluginRepository>()
    private val useCase = ResolvePluginVersionUseCase(pluginRepository)

    @Test
    fun `should return latest version for given OS`() {
        // given
        val plugin = Plugin(
            id = "kotlin-plugin",
            name = "Kotlin",
            versions = sortedSetOf(
                PluginVersion("1.0.0", setOf(OS.WINDOWS, OS.MAC), setOf(Architecture.X86_64, Architecture.ARM, Architecture.RISC_V)),
                PluginVersion("1.1.0", setOf(OS.WINDOWS), setOf(Architecture.ARM)),
            )
        )
        every { pluginRepository.findById("kotlin-plugin") } returns plugin
        // when
        val result = useCase.resolveBestMatch("kotlin-plugin", OS.WINDOWS, Architecture.ARM)

        // then
        assertEquals("1.1.0", result?.version)
    }
}