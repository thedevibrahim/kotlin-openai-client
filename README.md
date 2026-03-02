# Kotlin OpenAI Client

Lightweight Kotlin SDK for interacting with the OpenAI Chat API, with an optional Spring Boot starter for easy wiring in JVM services.

## What this repo is

This project provides:
- A small Kotlin client (Retrofit + OkHttp) for calling OpenAI Chat Completions
- A Spring Boot starter that auto-configures the client via application properties

## Features

- Simple API surface for chat completions
- OkHttp interceptor for `Authorization: Bearer ...`
- Clean request/response models
- Optional Spring Boot auto-configuration
- Small and easy to extend

## Modules

```
kotlin-openai-client/
│
├── openai-core/
│   ├── OpenAiClient.kt
│   └── API models
│
└── openai-spring-boot-starter/
    └── Spring Boot auto-configuration
```

## Quick Start (Core)

### Gradle

```kotlin
dependencies {
  implementation(project(":openai-core"))
}
```

### Example

```kotlin
val client = OpenAiClient("YOUR_API_KEY")

val resp = client.complete(
  ChatCompletionRequest(
    model = ChatCompletionRequest.Model.GPT_3_5_TURBO,
    messages = listOf(
      Message(role = "user", content = "Hello!")
    )
  )
)

println(resp.body()?.choices?.firstOrNull()?.message?.content)
```

## Spring Boot Starter

### Gradle

```kotlin
dependencies {
  implementation(project(":openai-spring-boot-starter"))
}
```

### application.yml

```yaml
openai:
  chatgpt:
    token: YOUR_API_KEY
```

### Inject the client

```kotlin
@Autowired
lateinit var openAiClient: OpenAiClient
```

## Notes

- If you plan to use this in a web server, consider adding coroutine support (non-blocking) and robust error handling.
- Model identifiers change over time; keep them configurable.

## Roadmap

- Coroutine-based API (`suspend` calls)
- Streaming responses
- Retry/backoff and better error models
- More configuration options for the Spring Boot starter (baseUrl, timeouts, defaults)

## License

MIT License
