package com.example.osplugin.infrastructure.repository

import com.example.osplugin.domain.model.Architecture
import com.example.osplugin.domain.model.OS
import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.model.PluginVersion
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RepositoryConfig {

    // Loads an in memory DB in the form of a hashmap
    @Bean
    fun pluginRepository(): InMemoryPluginRepository =
        InMemoryPluginRepository().apply {
            listOf(
                Plugin(
                    id = "text-formatter",
                    name = "Text Formatter",
                    versions = sortedSetOf(
                        PluginVersion("1.0.0", setOf(OS.WINDOWS, OS.LINUX), setOf(Architecture.ARM, Architecture.X86_64)),
                        PluginVersion("1.1.0", setOf(OS.WINDOWS, OS.LINUX, OS.MAC),setOf(Architecture.ARM, Architecture.X86_64, Architecture.RISC_V)),
                    )
                ),
                Plugin(
                    id = "image-compressor",
                    name = "Image Compressor",
                    versions = sortedSetOf(
                        PluginVersion("2.0.0", setOf(OS.WINDOWS, OS.MAC, OS.LINUX), setOf(Architecture.ARM)),
                        PluginVersion("2.1.0", setOf(OS.LINUX), setOf(Architecture.X86_64)),
                    )
                ),
                Plugin(
                    id = "syntax-highlighter",
                    name = "Syntax Highlighter",
                    versions = sortedSetOf(
                        PluginVersion("0.9.0", setOf(OS.LINUX), setOf(Architecture.ARM, Architecture.X86_64, Architecture.RISC_V)),
                        PluginVersion("1.0.0", setOf(OS.WINDOWS, OS.MAC, OS.LINUX),setOf(Architecture.ARM, Architecture.X86_64)),
                    )
                )
            ).onEach { save(it) }
        }
}
