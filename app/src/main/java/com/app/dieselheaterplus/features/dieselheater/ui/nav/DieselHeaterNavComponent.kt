package com.app.dieselheaterplus.features.dieselheater.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.dieselheaterplus.features.dieselheater.add.ui.AddHeaterScreen
import com.app.dieselheaterplus.features.dieselheater.edit.ui.EditHeaterScreen
import com.app.dieselheaterplus.features.dieselheater.status.ui.HeaterStatusScreen
import com.app.dieselheaterplus.features.dieselheater.ui.DieselHeaterScreen
import com.app.dieselheaterplus.features.dieselheater.ui.DieselHeaterViewModel
import com.app.dieselheaterplus.features.settings.ui.nav.SettingsRoute

object DieselHeaterRoute {
    const val DIESEL_HEATER = "diesel_heater"
    const val ADD_DIESEL_HEATER = "add_diesel_heater"
    const val DIESEL_HEATER_STATUS = "diesel_heater_status"
    const val EDIT_DIESEL_HEATER = "edit_diesel_heater"
}

fun NavGraphBuilder.dieselHeaterNav(
    navHostController: NavHostController,
    dieselHeaterViewModel: DieselHeaterViewModel
) {
    composable(route = DieselHeaterRoute.ADD_DIESEL_HEATER) {
        AddHeaterScreen {
            navHostController.navigate(DieselHeaterRoute.DIESEL_HEATER) {
                popUpTo(DieselHeaterRoute.ADD_DIESEL_HEATER) {
                    inclusive = true
                }
            }
        }
    }

    composable(route = DieselHeaterRoute.DIESEL_HEATER) {
        DieselHeaterScreen(
            viewModel = dieselHeaterViewModel,
            onStatus = {
                navHostController.navigate(route = DieselHeaterRoute.DIESEL_HEATER_STATUS)
            },
            onSettings = {
                navHostController.navigate(route = SettingsRoute.SETTINGS)
            }
        )
    }

    composable(route = DieselHeaterRoute.DIESEL_HEATER_STATUS) {
        HeaterStatusScreen() {
            // On back
            navHostController.popBackStack()
        }
    }

    composable(route = DieselHeaterRoute.EDIT_DIESEL_HEATER) {
        EditHeaterScreen {
            // On back
            navHostController.popBackStack()
        }
    }
}