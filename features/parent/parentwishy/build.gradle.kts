plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    id("org.jetbrains.kotlin.plugin.compose")

    //kotlin serialization
    id("org.jetbrains.kotlin.plugin.serialization") version "2.0.21"

    //hilt-ksp
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.hackathon.parentwishy"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //jetpack compose
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")

    //hilt navigation
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    //hilt-ksp
    implementation("com.google.dagger:hilt-android:2.51.1")
    ksp("com.google.dagger:hilt-android-compiler:2.51.1")

    //core:ui
    implementation(project(":core:ui"))

    //core:common
    implementation(project(":core:common"))

    //core:navigation
    implementation(project(":core:navigation"))

    //navigation compose
    implementation("androidx.navigation:navigation-compose:2.9.7")

    //kotlin serialization
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")

    // UI Testing
    implementation("androidx.compose.ui:ui-test-manifest")

    // UI Testing for Instrumentation
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")

    // Compose Material 3
    implementation("androidx.compose.material3:material3")

    // Foundation
    implementation("androidx.compose.foundation:foundation")

    // Lifecycle runtime
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")

    //core:network
    implementation(project(":core:network"))

    //network
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")
}