plugins {
    id("com.android.application")
}

android {
    namespace = "xyz.draumaz.hingepos"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "xyz.draumaz.hingepos"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
