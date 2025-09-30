package com.app.dieselheaterplus.features.settings.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.dieselheaterplus.features.dieselheater.ui.nav.DieselHeaterRoute
import com.app.dieselheaterplus.features.settings.ui.SettingsScreen
import com.app.dieselheaterplus.features.settings.ui.SettingsViewModel

object SettingsRoute {
    const val SETTINGS = "settings"
}

fun NavGraphBuilder.settingsNav(
    navHostController: NavHostController,
    settingsViewModel: SettingsViewModel
) {
    composable(route = SettingsRoute.SETTINGS) {
        SettingsScreen(
            viewModel = settingsViewModel,
            onBack = {
                // On back
                navHostController.popBackStack()
            },
            onEdit = {
                navHostController.navigate(route = DieselHeaterRoute.EDIT_DIESEL_HEATER)
            },
            onDeleteCache = {

            }
        )
    }
}