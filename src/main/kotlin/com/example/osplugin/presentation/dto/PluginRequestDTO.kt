package com.example.osplugin.presentation.dto

import com.example.osplugin.domain.model.Architecture
import com.example.osplugin.domain.model.OS
import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.model.PluginVersion
import java.util.*

data class PluginRequestDTO(
    val pluginId: String,
    val name: String,
    val versions: Set<PluginVersionRequestDTO>
) {
    fun toDomain(): Plugin {
        return Plugin(
            id = pluginId,
            name = name,
            versions = versions
                .map { it.toDomain() }
                .toSortedSet()
        )
    }
}


data class PluginVersionRequestDTO(
    val version: String,
    val supportedOS: Set<String>, // simple string list in JSON
    val supportedArchitecture: Set<String>
) {
    fun toDomain(): PluginVersion {
        return PluginVersion(
            version = version,
            supportedOS = supportedOS.map { OS.valueOf(it) }.toSet(),
            supportedArchitecture = supportedArchitecture.map { Architecture.valueOf(it) }.toSet()
        )
    }
}
