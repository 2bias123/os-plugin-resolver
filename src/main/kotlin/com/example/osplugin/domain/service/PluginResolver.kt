package com.example.osplugin.domain.service

import com.example.osplugin.domain.model.Architecture
import com.example.osplugin.domain.model.OS
import com.example.osplugin.domain.model.PluginVersion

interface PluginResolver {
    /**
     * Finds the newest compatible plugin version based on the users OS
     *
     * @param pluginId the id of the desired plugin
     * @param os the os the user is running
     * @return the latest compatible [PluginVersion]
     */
    fun resolveBestMatch(pluginId: String, os: OS, arch: Architecture): PluginVersion?
}