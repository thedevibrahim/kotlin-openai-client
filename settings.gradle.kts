apply(from = File(settingsDir, "gradle/repositoriesSettings.gradle.kts"))

rootProject.name = "kotlin-openai-client"

include(
    "openai-core",
    "openai-spring-boot-starter",
//    "notion-toggler-micronaut"
)
