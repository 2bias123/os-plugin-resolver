package com.example.osplugin.presentation.controller


import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@SpringBootTest
@AutoConfigureMockMvc
class PluginControllerIntegrationTest(
    @Autowired val mockMvc: MockMvc
) {
    @Test
    fun `POST plugin then resolve by OS`() {
        // given - JSON body
        val requestJson = """
            {
            "pluginId": "kotlin-plugin",
            "name": "kotlin",
            "versions": [
                {"version": "1.0.0", "supportedOS": ["WINDOWS", "MAC", "LINUX"], "supportedArchitecture": ["X86_64","ARM"]},
                {"version": "1.1.0", "supportedOS": ["WINDOWS"], "supportedArchitecture": ["ARM"]}
              ]
            }
        """.trimIndent()

        // when - send POST to add plugin
        mockMvc.perform(
            post("/api/v1/plugins")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson)
        ).andExpect { status().isOk }

        // then - resolve plugin version
        mockMvc.perform(get("/api/v1/plugins/kotlin-plugin/resolve?os=WINDOWS&arch=X86_64"))
            .andExpect { status().isOk }
            .andExpect { jsonPath("$.versions").value("1.0.0") }
    }
}