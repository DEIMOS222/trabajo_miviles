plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.prueba_movil"
<<<<<<< HEAD
    compileSdk = 35
=======
    compileSdk {
        version = release(37)
    }
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23

    defaultConfig {
        applicationId = "com.example.prueba_movil"
        minSdk = 24
<<<<<<< HEAD
        targetSdk = 35
=======
        targetSdk = 37
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

<<<<<<< HEAD
    // Configuración de firma para el APK release
    signingConfigs {
        create("release") {
            storeFile = file("release-key.jks")
            storePassword = "123456"
            keyAlias = "ventas_key"
            keyPassword = "123456"
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }

=======
    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
<<<<<<< HEAD

    buildFeatures {
        compose = true
    }

    // Solución al conflicto de licencias en los tests
    packaging {
        resources {
            excludes += "/META-INF/LICENSE.md"
            excludes += "/META-INF/LICENSE-notice.md"
        }
    }
=======
    buildFeatures {
        compose = true
    }
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
<<<<<<< HEAD

    // Dependencia explícita del runtime para evitar el error ComposableFunction0
    implementation("androidx.compose.runtime:runtime")

=======
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation("androidx.compose.material:material-icons-core")
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
<<<<<<< HEAD

    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test:core-ktx:1.6.1")
=======
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    val roomVersion = "2.8.5"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")
    implementation("androidx.navigation:navigation-compose:2.8.5")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("io.coil-kt:coil-compose:2.6.0")

    val camerax_version = "1.4.2"
    implementation("androidx.camera:camera-core:$camerax_version")
    implementation("androidx.camera:camera-camera2:$camerax_version")
    implementation("androidx.camera:camera-lifecycle:$camerax_version")
    implementation("androidx.camera:camera-view:$camerax_version")

<<<<<<< HEAD
    // ML Kit Barcode Scanning
    implementation("com.google.mlkit:barcode-scanning:17.3.0")

    // Testing: Kotest, JUnit 5 y MockK
    testImplementation("io.kotest:kotest-runner-junit5:5.8.0")
    testImplementation("io.kotest:kotest-assertions-core:5.8.0")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testImplementation("io.mockk:mockk:1.13.10")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0")

    // Testing UI: Compose UI Test
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.6.2")
    debugImplementation("androidx.compose.ui:ui-test-manifest:1.6.2")

    // Testing UI: MockK específico para correr en el entorno de Android
    androidTestImplementation("io.mockk:mockk-android:1.13.10")

    // Retrofit y Gson para consumir la API
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
=======
// ML Kit Barcode Scanning
    implementation("com.google.mlkit:barcode-scanning:17.3.0")
>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
}