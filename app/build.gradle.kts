plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.greemeow.greemobi"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.greemeow.greemobi"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
