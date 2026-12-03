plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.hozifa.baytalhikma"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.hozifa.baytalhikma"
        minSdk = 26          // Android 8+ (يشمل أندرويد 9)
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    androidResources { noCompress += listOf("ttf", "js") }
}
dependencies { implementation("androidx.webkit:webkit:1.11.0") }
