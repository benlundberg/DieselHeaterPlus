plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.kotlin.compose)
    //alias(libs.plugins.ksp)
    kotlin("kapt")
}

android {
    namespace = "com.app.dieselheaterplus"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.app.DieselHeaterPlus"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
        freeCompilerArgs = listOf("-XXLanguage:+PropertyParamAnnotationDefaultTargetMode")
    }
    hilt {
        enableAggregatingTask = false
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.foundation)

    // Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.material)
    implementation(libs.compose.ui)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.work.runtime.ktx)
    testImplementation(libs.junit.jupiter)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation(libs.androidx.material.icons.extended)

    // Hilt
    implementation(libs.hilt.android)
    //kapt(libs.hilt.compiler)
    kapt(libs.hilt.compiler)
    implementation(libs.hilt.compose)

    implementation(libs.androidx.hilt.work)
    kapt(libs.androidx.hilt.compiler)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson.converter)
    implementation(libs.gson)

    // Room
    implementation(libs.androidx.room.runtime)
    //annotationProcessor(libs.room.compiler)
    kapt(libs.room.compiler) // For Kotlin
    implementation(libs.androidx.room.ktx)

    // Phone validation
    implementation(libs.libphonenumber)

    testImplementation(libs.junit)
    testImplementation(libs.kotlin.mockito.kotlin) // Helper for Kotlin with Mockito

    // Coroutines testing
    testImplementation(libs.kotlinx.coroutines.test)

    // Optional: Turbine for testing Flows (very useful for StateFlow and SharedFlow)
    testImplementation(libs.turbine) // e.g., app.cash.turbine:turbine:1.1.0

    // Optional: androidx.arch.core:core-testing for LiveData/ViewModel testing (if using older patterns or for MainCoroutineRule)
    testImplementation(libs.androidx.core.testing)

    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}