package urent.tech.task.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CityModelApi(

    @SerialName("id")
    val id: Long,

    @SerialName("name")
    val name: String,

    @SerialName("country")
    val country: String,

    @SerialName("lat")
    val lat: Double,

    @SerialName("lon")
    val lon: Double,

    @SerialName("pop")
    val population: Long,
)
