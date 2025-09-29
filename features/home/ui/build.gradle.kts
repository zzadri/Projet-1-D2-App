plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.projet1diiage.home.ui"
    compileSdk = 36
    defaultConfig { minSdk = 29; targetSdk = 36 }
    buildFeatures { compose = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_11; targetCompatibility = JavaVersion.VERSION_11 }
    kotlinOptions { jvmTarget = "11" }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.bundles.compose.ui)
    implementation(libs.androidx.compose.material3)

    // Icônes (navbar, pictos)
    implementation("androidx.compose.material:material-icons-extended")

    // Données
    implementation(project(":features:reservation:domain"))
    implementation(project(":features:reservation:data"))
    implementation(project(":features:auth:domain"))

    debugImplementation(libs.androidx.compose.ui.tooling)
}
