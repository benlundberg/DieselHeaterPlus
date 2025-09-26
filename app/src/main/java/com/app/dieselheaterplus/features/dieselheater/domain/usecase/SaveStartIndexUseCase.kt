package com.app.dieselheaterplus.features.dieselheater.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import javax.inject.Inject

class SaveStartIndexUseCase @Inject constructor(
    private val dieselHeaterRepository: DieselHeaterRepository
) {

    suspend operator fun invoke(startIndex: Int) {
        val dieselHeater = dieselHeaterRepository.getDieselHeater()

        dieselHeater?.let {
            dieselHeaterRepository.saveDieselHeater(dieselHeater.copy(startIndex = startIndex))
        }
    }
}