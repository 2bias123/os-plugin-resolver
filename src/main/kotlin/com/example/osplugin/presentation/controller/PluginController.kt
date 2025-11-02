package com.example.osplugin.presentation.controller

import com.example.osplugin.application.usecase.AddPluginUseCase
import com.example.osplugin.application.usecase.GetAllPluginsUseCase
import com.example.osplugin.application.usecase.GetPluginByIdUseCase
import com.example.osplugin.application.usecase.ResolvePluginVersionUseCase
import com.example.osplugin.domain.model.Architecture
import com.example.osplugin.domain.model.OS
import com.example.osplugin.presentation.dto.PluginRequestDTO
import com.example.osplugin.presentation.dto.PluginResponseDTO
import com.example.osplugin.presentation.dto.toResponseDTO
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/plugins")
class PluginController(
    private val addPluginUseCase: AddPluginUseCase,
    private val getAllPluginsUseCase: GetAllPluginsUseCase,
    private val getPluginByIdUseCase: GetPluginByIdUseCase,
    private val resolvePluginVersionUseCase: ResolvePluginVersionUseCase
) {

    @PostMapping
    fun addPlugin(
        @RequestBody plugin: PluginRequestDTO
    ): ResponseEntity<PluginResponseDTO> {
        val domainPlugin = plugin.toDomain()
        val savedPlugin = addPluginUseCase.addPlugin(domainPlugin)
        return ResponseEntity.ok(savedPlugin.toResponseDTO())
    }

    @GetMapping
    fun getAllPlugins(): ResponseEntity<List<PluginResponseDTO>> {
        val plugins = getAllPluginsUseCase.getAll()
        val response = plugins.map { it.toResponseDTO() }
        return ResponseEntity.ok(response)
    }

    @GetMapping("/{id}")
    fun getPluginById(
        @PathVariable id: String
    ): ResponseEntity<PluginResponseDTO> =
        getPluginByIdUseCase.getById(id)
            .map { ResponseEntity.ok(it.toResponseDTO()) }
            .orElseGet { ResponseEntity.notFound().build() }


    @GetMapping("/{id}/resolve")
    fun resolvePlugin(
        @PathVariable id: String,
        @RequestParam os: String,
        @RequestParam arch: String
    ): ResponseEntity<Any> {
        val targetOs = enumValues<OS>().find { it.name.equals(os, ignoreCase = true) }
        ?: return ResponseEntity.notFound().build()

        val targetArch = enumValues<Architecture>().find { it.name.equals(arch, ignoreCase = true) }
            ?: return ResponseEntity.notFound().build()

        val version = resolvePluginVersionUseCase.resolveBestMatch(id, targetOs, targetArch)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(version.toResponseDTO())
    }
}