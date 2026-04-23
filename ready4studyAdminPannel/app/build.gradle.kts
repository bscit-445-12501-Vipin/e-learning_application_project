plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    namespace = "com.r4mika.ready4studyadminpannel"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.r4mika.ready4studyadminpannel"
        minSdk = 26
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        viewBinding = true
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}


dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.firebase.database)
    implementation(libs.firebase.storage)
    implementation(libs.firebase.auth)
    implementation(libs.core.ktx)
    implementation(libs.firebase.firestore.ktx)
    implementation(libs.firebase.messaging)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    //circle image for profile
    implementation ("de.hdodenhof:circleimageview:3.1.0")

    //picasso github dependency
    implementation ("com.squareup.picasso:picasso:2.8")

    //rounded image view
    implementation ("com.makeramen:roundedimageview:2.3.0")

    //upload reel view
    implementation ("com.github.bumptech.glide:glide:4.16.0")

    //upload notes
        implementation ("com.google.firebase:firebase-storage:20.2.1")
        implementation ("com.google.firebase:firebase-firestore:24.8.1")

    //live streaming
    implementation ("com.github.ZEGOCLOUD:zego_uikit_prebuilt_live_streaming_android:+")

    //live notification in user device
    implementation ("com.google.firebase:firebase-messaging:23.3.1")
}