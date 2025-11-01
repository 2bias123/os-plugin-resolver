package com.example.osplugin.domain.repository

import com.example.osplugin.domain.model.Plugin

interface PluginRepository {
    fun findById(id: String): Plugin?
    fun findAll(): List<Plugin>
    fun save(plugin: Plugin): Plugin
}