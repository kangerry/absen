plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
}

import java.util.Properties

val localProps = Properties()
val localPropsFile = rootProject.file("local.properties")
if (localPropsFile.exists()) {
    localPropsFile.inputStream().use { localProps.load(it) }
}

val backendEnvCandidates = listOf(
    rootProject.file("../backend/.env"),
    rootProject.file("../../backend/.env"),
    file("E:/absen/backend/.env")
)
val backendEnvFile = backendEnvCandidates.firstOrNull { it.exists() }
val backendEnvLines = if (backendEnvFile != null) backendEnvFile.readLines() else emptyList()
fun envValue(key: String): String = backendEnvLines.firstOrNull { it.trim().startsWith("$key=") }?.substringAfter("$key=")?.trim() ?: ""
val mapsProvider: String = (localProps.getProperty("MAPS_PROVIDER") ?: envValue("MAPS_PROVIDER")).ifBlank { "maptiler" }
val mapsTileKey: String = (localProps.getProperty("MAPS_TILE_KEY") ?: envValue("MAPS_TILE_KEY")).ifBlank { localProps.getProperty("MAPS_API_KEY") ?: envValue("MAPS_API_KEY") }

android {
    namespace = "com.absensi.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.absensi.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "MAPS_PROVIDER", "\"$mapsProvider\"")
        buildConfigField("String", "MAPS_TILE_KEY", "\"$mapsTileKey\"")
    }

    buildTypes {
        getByName("debug") {
            isMinifyEnabled = false
        }
        getByName("release") {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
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
        viewBinding = true
        buildConfig = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    implementation("com.google.android.gms:play-services-location:21.2.0")

    implementation("org.osmdroid:osmdroid-android:6.1.16")

    implementation("androidx.work:work-runtime-ktx:2.9.0")

    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
    implementation("androidx.cardview:cardview:1.0.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}

