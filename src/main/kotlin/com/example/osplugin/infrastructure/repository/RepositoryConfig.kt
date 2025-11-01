package com.example.osplugin.infrastructure.repository

import com.example.osplugin.domain.model.OS
import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.model.PluginVersion
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RepositoryConfig {

    @Bean
    fun pluginRepository(): InMemoryPluginRepository =
        InMemoryPluginRepository().apply {
            listOf(
                Plugin(
                    id = "text-formatter",
                    name = "Text Formatter",
                    versions = sortedSetOf(
                        PluginVersion("1.0.0", setOf(OS.WINDOWS, OS.LINUX)),
                        PluginVersion("1.1.0", setOf(OS.WINDOWS, OS.LINUX, OS.MAC))
                    )
                ),
                Plugin(
                    id = "image-compressor",
                    name = "Image Compressor",
                    versions = sortedSetOf(
                        PluginVersion("2.0.0", setOf(OS.WINDOWS, OS.MAC, OS.LINUX)),
                        PluginVersion("2.1.0", setOf(OS.LINUX))
                    )
                ),
                Plugin(
                    id = "syntax-highlighter",
                    name = "Syntax Highlighter",
                    versions = sortedSetOf(
                        PluginVersion("0.9.0", setOf(OS.LINUX)),
                        PluginVersion("1.0.0", setOf(OS.WINDOWS, OS.MAC, OS.LINUX))
                    )
                )
            ).onEach { save(it) }
        }
}
