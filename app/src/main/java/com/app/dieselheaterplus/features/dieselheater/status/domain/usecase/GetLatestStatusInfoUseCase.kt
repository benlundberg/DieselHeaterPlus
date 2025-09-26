package com.app.dieselheaterplus.features.dieselheater.status.domain.usecase

import com.app.dieselheaterplus.features.dieselheater.status.domain.StatusRepository
import com.app.dieselheaterplus.features.dieselheater.status.domain.model.StatusItem
import javax.inject.Inject

class GetLatestStatusInfoUseCase @Inject constructor(
    private val statusRepository: StatusRepository
) {
    suspend operator fun invoke(): StatusItem? {
        val statusList = statusRepository.getStatus()
        return statusList.firstOrNull()
    }
}