package urent.tech.task.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import urent.tech.task.ui.citiesList.CitiesListScreenComponent
import urent.tech.task.ui.cityDetails.CityDetailsScreenComponent

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = CitiesListRoute,
    ) {
        composable<CitiesListRoute> {
            CitiesListScreenComponent(
                onCityClick = { city ->
                    navController.navigate(
                        CityDetailsRoute(
                            name = city.name,
                            country = city.country,
                            population = city.population,
                        )
                    )
                },
            )
        }
        composable<CityDetailsRoute> {
            CityDetailsScreenComponent(
                onBackClick = navController::navigateUp,
            )
        }
    }
}
