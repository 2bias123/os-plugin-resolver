package com.example.osplugin.application.usecase

import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.repository.PluginRepository
import org.springframework.stereotype.Service

@Service
class AddPluginUseCase(
    private val pluginRepository: PluginRepository
) {
    fun addPlugin(plugin: Plugin): Plugin {
        return pluginRepository.save(plugin)
    }
}