package urent.tech.task.data.network.factory

import kotlinx.serialization.json.Json

val NetworkJson: Json = Json {
    ignoreUnknownKeys = true
    explicitNulls = false
}
