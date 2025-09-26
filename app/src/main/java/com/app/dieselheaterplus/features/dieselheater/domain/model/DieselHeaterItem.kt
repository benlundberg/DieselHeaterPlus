package com.app.dieselheaterplus.features.dieselheater.domain.model

data class DieselHeaterItem(
    val name: String,
    val prefix: String,
    val phoneNumber: String,
    val startIndex: Int = 0
) {
    val fullPhoneNumber: String
        get() = "$prefix$phoneNumber"

    val fullName: String
        get() = name.ifEmpty { fullPhoneNumber }
}