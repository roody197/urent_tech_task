package urent.tech.task.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CitiesPageModelApi(

    @SerialName("items")
    val items: List<CityModelApi>,

    @SerialName("page")
    val page: Int,

    @SerialName("limit")
    val limit: Int,

    @SerialName("total")
    val total: Int,
)
