package urent.tech.task.data.network.mapper

import urent.tech.task.data.network.model.CityModelApi
import urent.tech.task.domain.model.City

fun CityModelApi.toDomain(): City = City(
    id = id,
    name = name,
    country = country,
    population = population
)