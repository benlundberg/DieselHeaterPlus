package com.app.dieselheaterplus.shared

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.compose.rememberNavController
import com.app.dieselheaterplus.features.dieselheater.ui.DieselHeaterViewModel
import com.app.dieselheaterplus.features.settings.ui.SettingsViewModel
import com.app.dieselheaterplus.features.theme.ui.AppThemeWrapper
import com.app.dieselheaterplus.shared.ui.nav.NavigationComponent
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var requestPermissionLauncher: ActivityResultLauncher<Array<String>>
    private var lastRequestedViewModel: String? = null

    private val settingsViewModel: SettingsViewModel by viewModels()
    private val dieselHeaterViewModel: DieselHeaterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModels = mapOf(
            SettingsViewModel::class.java.simpleName to settingsViewModel,
            DieselHeaterViewModel::class.java.simpleName to dieselHeaterViewModel
        )

        requestPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { result: Map<String, Boolean> ->
            lastRequestedViewModel?.let { key ->
                viewModels[key]?.onPermissionResult(result)
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    settingsViewModel.requestPermission.collect { permission ->
                        lastRequestedViewModel = settingsViewModel::class.java.simpleName
                        requestPermissionLauncher.launch(permission)
                    }
                }

                launch {
                    dieselHeaterViewModel.requestPermission.collect { permission ->
                        lastRequestedViewModel = dieselHeaterViewModel::class.java.simpleName
                        requestPermissionLauncher.launch(permission)
                    }
                }
            }
        }

        enableEdgeToEdge()

        setContent {
            AppThemeWrapper {
                NavigationComponent(
                    navHostController = rememberNavController(),
                    dieselHeaterViewModel = dieselHeaterViewModel,
                    settingsViewModel = settingsViewModel
                )
            }
        }
    }
}