plugins {
    alias(libs.plugins.android.library)
}

kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())
}

android {
    namespace = "org.michaelbel.platform.common"
    compileSdk {
        version = release(libs.versions.compile.sdk.asProvider().get().toInt()) {
            minorApiLevel = libs.versions.compile.sdk.minor.get().toInt()
        }
    }
}

dependencies {
    api(libs.kotlinx.coroutines.android)
    api(libs.google.hilt.android)
}
