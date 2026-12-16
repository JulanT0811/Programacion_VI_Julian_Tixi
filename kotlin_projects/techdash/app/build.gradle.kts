import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

// NUNCA pongas contraseñas directamente en el código — usa local.properties (p22)
// KEYSTORE_PATH=/ruta/absoluta/techdash.jks
// KEYSTORE_PASSWORD=contraseña_store
// KEY_ALIAS=techdash-key
// KEY_PASSWORD=contraseña_key
val keystoreProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) load(file.inputStream())
}
val tieneKeystore = keystoreProperties["KEYSTORE_PATH"] != null

android {
    namespace = "com.ute.techdash"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.ute.techdash"
        minSdk = 24
        targetSdk = 37
        versionCode = 1          // ← entero que sube con cada release (nunca baja)
        versionName = "1.0.0"    // ← versión visible para el usuario

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        // Solo se configura si local.properties tiene los datos del keystore
        if (tieneKeystore) {
            create("release") {
                storeFile     = file(keystoreProperties["KEYSTORE_PATH"] as String)
                storePassword = keystoreProperties["KEYSTORE_PASSWORD"] as String
                keyAlias      = keystoreProperties["KEY_ALIAS"] as String
                keyPassword   = keystoreProperties["KEY_PASSWORD"] as String
            }
        }
    }

    buildTypes {
        release {
            if (tieneKeystore) {
                signingConfig = signingConfigs.getByName("release")
            }
            // R8 activado (equivale a isMinifyEnabled = true en AGP 9)
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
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
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    // collectAsStateWithLifecycle() vive aquí — sin esta dependencia no compila
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")

    // ── Navigation Compose (Paso 3) ────────────────────────────────────────
    implementation("androidx.navigation:navigation-compose:2.8.5")

    // ── Retrofit + Gson (Paso 5) ───────────────────────────────────────────
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // ── Coroutines (necesario para viewModelScope) ─────────────────────────
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // ── Coil: carga de imágenes desde URL (Paso 5) ────────────────────────
    implementation("io.coil-kt:coil-compose:2.7.0")
    implementation("androidx.compose.material:material-icons-extended")

    // CameraX
    val cameraxVersion = "1.4.1"
    implementation("androidx.camera:camera-core:$cameraxVersion")
    implementation("androidx.camera:camera-camera2:$cameraxVersion")
    implementation("androidx.camera:camera-lifecycle:$cameraxVersion")
    implementation("androidx.camera:camera-view:$cameraxVersion")
    implementation("androidx.camera:camera-video:$cameraxVersion")
    // Media3 / ExoPlayer para reproducción de video
    val media3Version = "1.6.1"   // media3-ui-compose no existe en 1.5.1
    implementation("androidx.media3:media3-exoplayer:$media3Version")
    implementation("androidx.media3:media3-ui:$media3Version")
    implementation("androidx.media3:media3-exoplayer-hls:$media3Version")   // streaming HLS
    implementation("androidx.media3:media3-exoplayer-dash:$media3Version")  // streaming DASH
    implementation("androidx.media3:media3-session:$media3Version")         // MediaSession
    implementation("androidx.media3:media3-ui-compose:$media3Version")      // controles Compose
    implementation("androidx.media3:media3-datasource-okhttp:$media3Version") // red con OkHttp

    // Ubicación
    implementation("com.google.android.gms:play-services-location:21.3.0")
    // Soporte de coroutines para Tasks de Play Services — necesario para .await() en lastLocation
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.8.1")
    // Google Maps Compose (para visualizar la ubicación)
    implementation("com.google.maps.android:maps-compose:6.2.0")

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // Room  ← usa 2.7.0+; versiones anteriores fallan con KSP2 ("unexpected jvm signature V")
    val roomVersion = "2.7.0"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")           // ← usa ksp(), no kapt()

    // Firebase BOM — versiones compatibles entre sí (p20)
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-messaging-ktx")
    implementation("com.google.firebase:firebase-analytics-ktx")  // opcional
}