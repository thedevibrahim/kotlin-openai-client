package com.github.thedevibrahim.openai.boot.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "openai.chatgpt")
data class OpenAiProperties(
    val token: String,
)
