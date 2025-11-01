package com.example.osplugin.application.usecase

import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.repository.PluginRepository
import org.springframework.stereotype.Service

@Service
class GetAllPluginsUseCase(
    private val pluginRepository: PluginRepository
) {

    fun getAll(): List<Plugin> {
        return pluginRepository.findAll()
    }
}