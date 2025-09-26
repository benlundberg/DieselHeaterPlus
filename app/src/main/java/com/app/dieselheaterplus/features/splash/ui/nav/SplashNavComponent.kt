package com.app.dieselheaterplus.features.splash.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.dieselheaterplus.features.dieselheater.ui.nav.DieselHeaterRoute
import com.app.dieselheaterplus.features.splash.ui.SplashScreen

object SplashRoute {
    const val SPLASH = "splash"
}

fun NavGraphBuilder.splashNav(
    navHostController: NavHostController
) {
    composable(route = SplashRoute.SPLASH) {
        SplashScreen { dieselHeaterExists ->
            if (dieselHeaterExists) {
                navHostController.navigate(DieselHeaterRoute.DIESEL_HEATER) {
                    popUpTo(SplashRoute.SPLASH) {
                        inclusive = true
                    }
                }
            } else {
                navHostController.navigate(DieselHeaterRoute.ADD_DIESEL_HEATER) {
                    popUpTo(SplashRoute.SPLASH) {
                        inclusive = true
                    }
                }
            }
        }
    }
}