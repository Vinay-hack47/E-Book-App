plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)


    //paste in the plugins of App level Gradle

//    id("kotlin-kapt")
//    id("com.google.devtools.ksp")
    alias(libs.plugins.dagger.hilt.android)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.ebook_app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.ebook_app"
        minSdk = 24
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.firebase.database)
    implementation(libs.firebase.storage)
    implementation(libs.material)
    implementation(libs.litert.support.api)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)


    // Paste in dependencies of app level gradle

// this is for extra icons implementation("androidx.compose.material:material-icons-extended:1.6.8")

// this ia for hillt dependency injection
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    ksp("androidx.hilt:hilt-compiler:1.2.0")

    // this is for using hiltviewModel
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

//    kapt("androidx.hilt:hilt-compiler:1.2.0")

    // for the navigation
    implementation("androidx.navigation:navigation-compose:2.8.0")


// for the serialization
//    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:2.0.21")

    // this is for coil
    implementation("io.coil-kt:coil-compose:2.6.0")

    //pdf
    implementation("io.github.grizzi91:bouquet:1.1.2")
}