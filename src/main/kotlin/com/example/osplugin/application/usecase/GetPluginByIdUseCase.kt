package com.example.osplugin.application.usecase

import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.repository.PluginRepository
import org.springframework.stereotype.Service
import java.util.Optional

@Service
class GetPluginByIdUseCase(
    private val pluginRepository: PluginRepository

) {
    fun getById(id: String): Optional<Plugin> {
        return Optional.ofNullable(pluginRepository.findById(id))
    }
}