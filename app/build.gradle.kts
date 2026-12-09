plugins { id("com.android.application") }

android {
    namespace = "fr.jeremy.lebac"
    compileSdk = 34
    defaultConfig {
        applicationId = "fr.jeremy.lebac"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    signingConfigs {
        create("tv") {
            storeFile = rootProject.file("keystore/lebac.jks")
            storePassword = "lebac-tv"
            keyAlias = "lebac"
            keyPassword = "lebac-tv"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("tv")
        }
    }
    lint {
        checkReleaseBuilds = false
        abortOnError = false
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
