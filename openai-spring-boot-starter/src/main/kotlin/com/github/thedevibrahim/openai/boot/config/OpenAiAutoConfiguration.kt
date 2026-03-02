package com.github.thedevibrahim.openai.boot.config

import com.github.thedevibrahim.openai.core.OpenAiClient
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Suppress("SpringFacetCodeInspection")
@Configuration
@EnableConfigurationProperties(OpenAiProperties::class)
@ConditionalOnProperty(prefix = "openai.chatgpt", name = ["token"])
class OpenAiAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    fun openAiClient(properties: OpenAiProperties): OpenAiClient = OpenAiClient(properties.token)
}
