package com.example.osplugin.infrastructure.repository

import com.example.osplugin.domain.model.Plugin
import com.example.osplugin.domain.repository.PluginRepository
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryPluginRepository: PluginRepository {

    val plugins = ConcurrentHashMap<String, Plugin>()

    override fun findById(id: String): Plugin? = plugins[id]

    override fun findAll(): List<Plugin> = plugins.values.toList()

    override fun save(plugin: Plugin): Plugin {
        plugins[plugin.id] = plugin
        return plugin
    }
}