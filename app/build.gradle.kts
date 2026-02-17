plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.tewahh.moneyempire"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.tewahh.moneyempire"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation("com.google.android.gms:play-services-ads:23.0.0")
    implementation(libs.firebase.database)
    implementation(libs.firebase.firestore)
    implementation(libs.billing)
}