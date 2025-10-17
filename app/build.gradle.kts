plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "net.workSation.workstationexampleapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "net.workSation.workstationexampleapp"
        minSdk = 28
        targetSdk = 36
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

        debug {
            // Debug-only config
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
            isDebuggable = true
        }
        create("staging") {
            initWith(buildTypes.getByName("debug"))
            matchingFallbacks += listOf("debug")

            applicationIdSuffix = ".staging"
            versionNameSuffix = "-staging"

            buildConfigField("String", "BASE_URL", "\"https://staging.api.example.com/\"")

            isMinifyEnabled = false
            isDebuggable = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    flavorDimensions += "region"

    productFlavors {
        create("egypt") {
            dimension = "region"
            applicationIdSuffix = ".eg"
            versionNameSuffix = "-egypt"
            buildConfigField("String", "DEFAULT_LANGUAGE", "\"ar\"")
        }

        create("saudiArabia") {
            dimension = "region"
            applicationIdSuffix = ".sa"
            versionNameSuffix = "-saudi"
            buildConfigField("String", "DEFAULT_LANGUAGE", "\"ar\"")

        }

        create("china") {
            dimension = "region"
            applicationIdSuffix = ".cn"
            versionNameSuffix = "-china"
            buildConfigField("String", "DEFAULT_LANGUAGE", "\"zh\"")
        }
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    implementation(libs.androidx.navigation.compose)

//    implementation(project(":pets-core"))

    releaseImplementation("net.worksation.core:worksation-core:1.0.4-RELEASE")
    debugImplementation("net.worksation.core:worksation-core:1.0.4-Debug")
}