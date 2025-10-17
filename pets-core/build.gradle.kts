plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    id("maven-publish")
}


val libVersion = project.property("LIB_VERSION").toString()
project.version =  libVersion

// 2. Add the publishing configuration
publishing {
    publications {
        // Publication for the RELEASE build type
        create<MavenPublication>("release") {
            // Configuration must be done inside afterEvaluate to ensure components are ready
            afterEvaluate {
                from(components["release"])
            }

            // Define coordinates for the artifact
            groupId = "net.worksation.core"
            artifactId = "worksation-core"
            version = "${project.version}-RELEASE" // Use a version identifier for release
        }

        // Publication for the DEBUG build type
        create<MavenPublication>("debug") {
            afterEvaluate {
                from(components["debug"])
            }

            // Define coordinates for the artifact (often use a 'SNAPSHOT' or 'DEBUG' suffix)
            groupId = "net.worksation.core"
            artifactId = "worksation-core"
            version = "${project.version}-Debug" // Use a version identifier for debug/snapshot
        }
    }
}

android {
    namespace = "net.worksation.core"
    compileSdk = 36

    defaultConfig {
        minSdk = 28
        targetSdk = 36

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            buildConfigField("String", "BASE_URL", "\"https://release.api.example.com/\"")
        }

        debug {
            // Debug-only config
            buildConfigField("String", "BASE_URL", "\"https://api.petfinder.com/\"")
        }

        create("staging") {
            initWith(buildTypes.getByName("debug"))
            matchingFallbacks += listOf("debug")
            buildConfigField("String", "BASE_URL", "\"https://staging.api.example.com/\"")
            isMinifyEnabled = false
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
        buildConfig = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    implementation(libs.androidx.datastore.preferences)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.logging.interceptor)
    implementation(libs.retrofit2.kotlin.coroutines.adapter)
    implementation(libs.gson)

    api(libs.koin.android)
    api(libs.koin.compose)
    api(libs.koin.composeVM)
}