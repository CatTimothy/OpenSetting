plugins {
    id("com.android.application")
}

android {
    namespace = "cc.cattimothy.opensetting"
    compileSdk = 36

    // Java only: stops AGP from bundling the Kotlin standard library.
    enableKotlin = false

    defaultConfig {
        applicationId = "cc.cattimothy.opensetting"
        // Only framework APIs that exist since API 1 are used. Keep it dependency-free:
        // any AndroidX library would raise this considerably.
        minSdk = 1
        targetSdk = 36
        versionCode = 2
        versionName = "1.0.1"

        // The only vector is used by the API 26+ adaptive icon, so no PNG fallbacks.
        vectorDrawables.generatedDensities()
    }

    // Set by the release workflow. Without it, release APKs are built unsigned.
    val keystoreFile = providers.environmentVariable("KEYSTORE_FILE").orNull
    if (keystoreFile != null) {
        signingConfigs.create("release") {
            storeFile = file(keystoreFile)
            storePassword = providers.environmentVariable("KEYSTORE_PASSWORD").get()
            keyAlias = providers.environmentVariable("KEY_ALIAS").get()
            keyPassword = providers.environmentVariable("KEY_PASSWORD").get()
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.findByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
        }
    }

    // This block is encrypted with a Google key, so F-Droid cannot inspect it.
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
