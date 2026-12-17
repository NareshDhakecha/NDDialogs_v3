plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.ndsoftwares.dialogs.calc"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }
    publishing {
        singleVariant("release")
    }
    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }

}

dependencies {
    implementation(project(":core"))
    implementation("com.github.NareshDhakecha:CalendarView_v3:1.0.0")
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.commons.lang3)
    implementation(libs.exp4j)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}