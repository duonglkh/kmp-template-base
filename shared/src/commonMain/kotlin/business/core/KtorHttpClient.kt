package business.core

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.observer.ResponseObserver
import io.ktor.client.plugins.websocket.WebSockets
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json

/**
 * Generic Ktor HTTP client factory. Add auth interceptor / 401 handling /
 * custom headers per project in your own wrapper.
 */
object KtorHttpClient {

    @OptIn(ExperimentalSerializationApi::class)
    fun httpClient(json: Json) = HttpClient {
        expectSuccess = false

        install(HttpTimeout) {
            val timeout = 60_000L
            connectTimeoutMillis = timeout
            requestTimeoutMillis = timeout
            socketTimeoutMillis = timeout
        }

        install(WebSockets)

        install(ResponseObserver) {
            onResponse { response ->
                println("HTTP status: ${response.status.value}")
            }
        }

        install(Logging) {
            level = LogLevel.ALL
            logger = object : Logger {
                override fun log(message: String) {
                    println("KtorHttpClient: $message")
                }
            }
        }

        install(ContentNegotiation) {
            json(json)
        }
    }
}
