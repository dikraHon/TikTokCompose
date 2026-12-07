plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "com.app.tiktokcompose"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.app.tiktokcompose"
        minSdk = 28
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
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
    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(project(":core"))
    implementation(project(":navigation"))
    implementation(project(":feature:movies"))
    implementation(project(":feature:menu"))
    implementation(project(":feature:moviedetails"))
    implementation(project(":feature:daggervisualizer"))
    implementation(project(":di"))

    implementation(project(projectPath = ":keyboardDikra"))
    implementation(project(projectPath = ":showCodeAndroidDikra"))
    implementation(project(projectPath = ":riveExample"))
    implementation(project(projectPath = ":hazeEffects"))
    implementation(project(projectPath = ":daggerVisualizer"))
    implementation(project(projectPath = ":shimmerSkeleton"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.0")
    implementation("androidx.navigation:navigation-compose:2.8.8")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.rive.android)
    implementation(libs.haze)
    implementation(libs.haze.glass)
    implementation(libs.haze.blur)
}
