plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.roomexample25"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.roomexample25"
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
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.room.common.jvm)
    implementation(libs.room.runtime)
    annotationProcessor(libs.room.compiler)
    // https://mvnrepository.com/artifact/androidx.room/room-runtime
    runtimeOnly("androidx.room:room-runtime:2.7.2")
    // https://mvnrepository.com/artifact/androidx.room/room-runtime-android
    runtimeOnly("androidx.room:room-runtime-android:2.7.2")
// https://mvnrepository.com/artifact/androidx.room/room-common
    runtimeOnly("androidx.room:room-common:2.7.2")
    // https://mvnrepository.com/artifact/androidx.room/room-rxjava2
    runtimeOnly("androidx.room:room-rxjava2:2.7.2")
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}