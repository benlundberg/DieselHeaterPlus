package com.app.dieselheaterplus.shared.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.app.dieselheaterplus.features.dieselheater.ui.DieselHeaterViewModel
import com.app.dieselheaterplus.features.dieselheater.ui.nav.dieselHeaterNav
import com.app.dieselheaterplus.features.settings.ui.SettingsViewModel
import com.app.dieselheaterplus.features.settings.ui.nav.settingsNav
import com.app.dieselheaterplus.features.splash.ui.nav.SplashRoute
import com.app.dieselheaterplus.features.splash.ui.nav.splashNav

@Composable
fun NavigationComponent(
    navHostController: NavHostController,
    dieselHeaterViewModel: DieselHeaterViewModel,
    settingsViewModel: SettingsViewModel
) {
    NavHost(
        navController = navHostController,
        startDestination = SplashRoute.SPLASH
    ) {
        splashNav(navHostController)
        dieselHeaterNav(navHostController, dieselHeaterViewModel)
        settingsNav(navHostController, settingsViewModel)
    }
}