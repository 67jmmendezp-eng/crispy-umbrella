plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

val backendUrl = (project.findProperty("VIDACONTIGO_BACKEND_URL") as? String)
    ?.takeIf { it.isNotBlank() }
    ?: ""

android {
    namespace = "es.vidacontigo"
    compileSdk = 35
    defaultConfig {
        applicationId = "es.vidacontigo"
        minSdk = 26
        targetSdk = 35
        versionCode = 5
        versionName = "5.0"
        buildConfigField("String", "BACKEND_URL", "\"$backendUrl\"")
    }
    // Clave fija: cada APK nuevo se instala encima del anterior sin perder los datos.
    signingConfigs {
        create("vida") {
            storeFile = file("vidacontigo.keystore")
            storePassword = "vidacontigo2026"
            keyAlias = "vidacontigo"
            keyPassword = "vidacontigo2026"
        }
    }
    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("vida")
        }
        release {
            signingConfig = signingConfigs.getByName("vida")
            isMinifyEnabled = false
            isShrinkResources = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.10.01"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    testImplementation("junit:junit:4.13.2")
}
