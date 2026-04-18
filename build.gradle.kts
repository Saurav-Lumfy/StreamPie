// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
//
//android {
//    compileSdk = 34
//
//    defaultConfig {
//        minSdk = 24          // Camera2 + MediaCodec hardware encoding
//        targetSdk = 34
//    }
//
//    buildFeatures {
//        compose = true
//    }
//
//    composeOptions {
//        kotlinCompilerExtensionVersion = "1.5.11"
//    }
//}
//
//dependencies {
//
//    // ── Jetpack Compose BOM (manages all compose versions together) ──────────
//    val composeBom = platform("androidx.compose:compose-bom:2024.04.01")
//    implementation(composeBom)
//
//    implementation("androidx.compose.ui:ui")
//    implementation("androidx.compose.ui:ui-tooling-preview")
//    implementation("androidx.compose.material3:material3")
//    implementation("androidx.compose.material:material-icons-extended")   // ← for all Icons.*
//
//    // ── Activity & ViewModel ─────────────────────────────────────────────────
//    implementation("androidx.activity:activity-compose:1.9.0")
//    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
//    implementation("androidx.activity:activity-ktx:1.9.0") // Required for 'by viewModels()'
//    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")  // collectAsStateWithLifecycle
//
//    // ── Navigation (for moving between screens) ──────────────────────────────
//    implementation("androidx.navigation:navigation-compose:2.7.7")
//
//    // ── Debug tooling ────────────────────────────────────────────────────────
//    debugImplementation("androidx.compose.ui:ui-tooling")
//    debugImplementation("androidx.compose.ui:ui-test-manifest")
//}