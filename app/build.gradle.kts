plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.plural_pinelabs.infinitydemoapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.plural_pinelabs.infinitydemoapp"
        minSdk = 26
        targetSdk = 35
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
    kotlinOptions {
        jvmTarget = "11"
    }
}



dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    implementation ("com.airbnb.android:lottie:6.0.0")
    implementation(files("/libs/InfinitySDK.aar"))
//    implementation("com.github.plural-pinelabs:Infinity_Checkout_Android:35")

    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.shimmer)
    implementation(libs.retrofit.logging.interceptor)
    implementation(libs.clevertap)
    implementation(libs.coil)
    implementation(libs.coil.svg)
    implementation ("com.journeyapps:zxing-android-embedded:4.3.0")


}