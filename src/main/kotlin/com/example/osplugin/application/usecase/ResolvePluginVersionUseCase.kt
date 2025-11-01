package com.example.osplugin.application.usecase

import com.example.osplugin.domain.model.OS
import com.example.osplugin.domain.model.PluginVersion
import com.example.osplugin.domain.repository.PluginRepository
import com.example.osplugin.domain.service.PluginResolver
import org.springframework.stereotype.Service

@Service
class ResolvePluginVersionUseCase(
    private val pluginRepository: PluginRepository
) : PluginResolver {

    override fun resolveBestMatch(pluginId: String, os: OS): PluginVersion? {
        val plugin = pluginRepository.findById(pluginId) ?: return null

        return plugin.versions.firstOrNull { it.supports(os) }
    }
}