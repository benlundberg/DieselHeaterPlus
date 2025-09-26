package com.app.dieselheaterplus.features.splash.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import javax.inject.Inject

class DieselHeaterExistsUseCase @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository
) {
    suspend operator fun invoke(): Boolean {
        val heater = dieselHeaterRepository.getDieselHeater()
        return heater != null
    }
}