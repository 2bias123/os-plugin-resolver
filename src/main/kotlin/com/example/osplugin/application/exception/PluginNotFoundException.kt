package com.example.osplugin.application.exception

class PluginNotFoundException (
        val pluginId: String,
        message: String = "Plugin with id '${pluginId}' not found."
): RuntimeException(message)