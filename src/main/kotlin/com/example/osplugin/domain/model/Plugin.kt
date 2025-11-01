package com.example.osplugin.domain.model

import java.util.SortedSet

data class Plugin(val id: String, val name: String, val versions: SortedSet<PluginVersion>)

