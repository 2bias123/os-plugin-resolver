package com.example.osplugin.application.usecase

import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.repository.PluginRepository
import org.springframework.stereotype.Service
import java.util.Optional

@Service
class AddPluginUseCase(
    private val pluginRepository: PluginRepository
) {
    fun addPlugin(plugin: Plugin) {
        return pluginRepository.save(plugin)
    }
}