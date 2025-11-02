package com.example.osplugin.presentation.dto

import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.model.PluginVersion

data class PluginResponseDTO(
    val id: String,
    val name: String,
    val versions: List<PluginVersionResponseDTO>
)

data class PluginVersionResponseDTO(
    val version: String,
    val supportedOS: List<String>,
    val supportedArchitecture: List<String>
)

fun Plugin.toResponseDTO(): PluginResponseDTO =
    PluginResponseDTO(
        id = id,
        name = name,
        versions = versions.map { it.toResponseDTO() }
    )

fun PluginVersion.toResponseDTO(): PluginVersionResponseDTO =
    PluginVersionResponseDTO(
        version = version,
        supportedOS = supportedOS.map { it.name },
        supportedArchitecture = supportedArchitecture.map { it.name }
    )
