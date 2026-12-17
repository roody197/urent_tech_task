package urent.tech.task.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object CitiesListRoute

@Serializable
data class CityDetailsRoute(
    val name: String,
    val country: String,
    val population: Long,
)
