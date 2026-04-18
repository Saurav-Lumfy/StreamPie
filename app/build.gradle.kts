plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.android) // Use the alias from your version catalog
}

android {
    namespace = "com.Lumfy.streampie"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.Lumfy.streampie"
        minSdk = 29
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // Jetpack Compose BOM
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // UI & Navigation
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.ktx)

    // Icons and Lifecycle (Required for your SettingsScreen)
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    debugImplementation(libs.androidx.compose.ui.tooling)
}

//plugins {
//    alias(libs.plugins.android.application)
//    alias(libs.plugins.kotlin.compose)
//}
//android {
//    namespace = "com.Lumfy.streampie"
//    compileSdk {
//        version = release(35)
//    }
//
//    defaultConfig {
//        applicationId = "com.Lumfy.streampie"
//        minSdk = 29
//        targetSdk = 35
//        versionCode = 1
//        versionName = "1.0"
//
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_11
//        targetCompatibility = JavaVersion.VERSION_11
//    }
//    buildFeatures {
//        compose = true
//    }
//}
//
//dependencies {
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.lifecycle.runtime.ktx)
//    implementation(libs.androidx.activity.compose)
//    implementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.compose.ui)
//    implementation(libs.androidx.compose.ui.graphics)
//    implementation(libs.androidx.compose.ui.tooling.preview)
//    implementation(libs.androidx.compose.material3)
//    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)
//    implementation("androidx.activity:activity-ktx:1.9.0")
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
//    androidTestImplementation(platform(libs.androidx.compose.bom))
//    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
//    debugImplementation(libs.androidx.compose.ui.tooling)
//    debugImplementation(libs.androidx.compose.ui.test.manifest)
//
//    // 1. For extended icons like HighQuality, Speed, etc.
//    implementation("androidx.compose.material:material-icons-extended")
//
//    // 2. For the viewModel() function
//    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
//
//    // 3. For collectAsStateWithLifecycle()
//    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")
//
//    // Ensure you use the same version for both lifecycle libraries
//    val lifecycle_version = "2.8.4"
//
//// 1. Extended icons (Must include version if not strictly managed by BOM)
//    implementation("androidx.compose.material:material-icons-extended:1.6.8")
//
//// 2. ViewModel for Compose
//    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:$lifecycle_version")
//
//// 3. Lifecycle Runtime for collectAsStateWithLifecycle
//    implementation("androidx.lifecycle:lifecycle-runtime-compose:$lifecycle_version")
//}