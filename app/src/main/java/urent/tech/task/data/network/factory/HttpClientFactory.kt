package urent.tech.task.data.network.factory

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.serialization.kotlinx.json.json

object HttpClientFactory {

    private const val TIMEOUT_MS = 15_000L
    private const val BASE_URL = "http://dev-dep.tools.urent.tech:8080/"

    fun create(): HttpClient = HttpClient(OkHttp) {
        expectSuccess = true

        defaultRequest { url(BASE_URL) }

        install(ContentNegotiation) { json(NetworkJson) }

        install(HttpTimeout) {
            requestTimeoutMillis = TIMEOUT_MS
            connectTimeoutMillis = TIMEOUT_MS
            socketTimeoutMillis = TIMEOUT_MS
        }
    }
}
