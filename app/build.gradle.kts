plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.asami.modeling"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.asami.modeling"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}
