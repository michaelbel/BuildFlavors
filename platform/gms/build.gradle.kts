plugins {
    alias(libs.plugins.android.library)
}

kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())
}

android {
    namespace = "org.michaelbel.platform.gms"
    compileSdk {
        version = release(libs.versions.compile.sdk.asProvider().get().toInt()) {
            minorApiLevel = libs.versions.compile.sdk.minor.get().toInt()
        }
    }
}

dependencies {
    implementation(projects.platform.common)
    implementation(libs.google.firebase.analytics.ktx)
}
