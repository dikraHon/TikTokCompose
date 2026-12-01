plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.app.tiktokcompose.domain"
    compileSdk = 37

    defaultConfig {
        minSdk = 28
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.retrofit.converter.gson)
    implementation("javax.inject:javax.inject:1")
}
