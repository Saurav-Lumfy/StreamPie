# Settings Screen — Integration Guide

## 1. Project Structure

Place each file in the correct package folder:

```
app/src/main/java/com/example/livestreamer/
├── model/
│   └── StreamSettings.kt          ← enums + data class
└── ui/
    └── settings/
        ├── SettingsViewModel.kt    ← state management
        ├── SettingsComponents.kt   ← reusable UI widgets
        └── SettingsScreen.kt       ← main screen composable
```

---

## 2. build.gradle.kts (app module)

Add / confirm these inside the `dependencies { }` block:

```kotlin
dependencies {

    // ── Jetpack Compose BOM (manages all compose versions together) ──────────
    val composeBom = platform("androidx.compose:compose-bom:2024.04.01")
    implementation(composeBom)

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")   // ← for all Icons.*

    // ── Activity & ViewModel ─────────────────────────────────────────────────
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")  // collectAsStateWithLifecycle

    // ── Navigation (for moving between screens) ──────────────────────────────
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // ── Debug tooling ────────────────────────────────────────────────────────
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
```

Also confirm in the `android { }` block:

```kotlin
android {
    compileSdk = 34

    defaultConfig {
        minSdk = 24          // Camera2 + MediaCodec hardware encoding
        targetSdk = 34
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.11"
    }
}
```

---

## 3. Navigation Setup (MainActivity.kt or NavGraph.kt)

If you are using **Jetpack Navigation Compose**, register the route like this:

```kotlin
// NavGraph.kt  (or inside setContent in MainActivity.kt)

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.livestreamer.ui.settings.SettingsScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "auth") {

        composable("auth") {
            // AuthScreen(onNext = { navController.navigate("settings") })
        }

        composable("settings") {
            SettingsScreen(
                onBack  = { navController.popBackStack() },
                onSave  = { settings ->
                    // Store settings (SharedPreferences / DataStore / pass via nav args)
                    navController.navigate("permissions")
                }
            )
        }

        composable("permissions") {
            // PermissionsScreen(...)
        }

        composable("home") {
            // HomeScreen(...)
        }
    }
}
```

Then call `AppNavGraph()` from your `MainActivity`:

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {          // or your custom theme wrapper
                AppNavGraph()
            }
        }
    }
}
```

---

## 4. Passing Settings to the Next Screen

The simplest approach for Phase 1 is to use a **shared ViewModel** scoped to the Activity:

```kotlin
// In MainActivity.kt
class MainActivity : ComponentActivity() {
    // Single ViewModel instance shared across all screens
    private val settingsViewModel: SettingsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavGraph(settingsViewModel)
        }
    }
}

// Pass it into the nav graph
@Composable
fun AppNavGraph(settingsViewModel: SettingsViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "settings") {
        composable("settings") {
            SettingsScreen(
                viewModel = settingsViewModel,
                onBack  = { navController.popBackStack() },
                onSave  = { navController.navigate("home") }
            )
        }
        composable("home") {
            // HomeScreen can also accept the same settingsViewModel
        }
    }
}
```

---

## 5. Running on a Physical Android Device

### Step-by-step:

1. **Enable Developer Options** on your phone  
   → Settings → About Phone → tap **Build Number** 7 times

2. **Enable USB Debugging**  
   → Settings → Developer Options → toggle **USB Debugging ON**

3. **Connect via USB**  
   → Use a data cable (not charge-only)  
   → Accept the "Allow USB Debugging?" prompt on the phone

4. **Select your device in Android Studio**  
   → Top toolbar → device dropdown → your phone should appear (e.g., `Pixel 7 API 34`)

5. **Run the app**  
   → Press the green ▶ **Run** button (Shift+F10)  
   → Android Studio will build, install, and launch automatically

---

## 6. Troubleshooting Common Issues

| Problem | Fix |
|---|---|
| Device not showing in dropdown | Check USB cable · re-enable USB debugging · install phone's OEM USB driver (Windows) |
| `Unresolved reference: Icons.Default.HighQuality` | Add `androidx.compose.material:material-icons-extended` to Gradle |
| `collectAsStateWithLifecycle` not found | Add `lifecycle-runtime-compose` dependency |
| Build error: Compose not enabled | Ensure `buildFeatures { compose = true }` is in `android {}` |
| App crashes on launch | Check `minSdk` is 24+ · run Logcat in Android Studio for the stack trace |
| Emulator is slow | Use a physical device or enable Hardware Acceleration in AVD settings |

---

## 7. Quick Sync Checklist

```
[ ] Files placed in correct package folders
[ ] Gradle dependencies added
[ ] Project synced  (File → Sync Project with Gradle Files)
[ ] Build succeeds  (Build → Make Project  /  Ctrl+F9)
[ ] Device visible in Android Studio toolbar
[ ] App runs on device via Run button
```
