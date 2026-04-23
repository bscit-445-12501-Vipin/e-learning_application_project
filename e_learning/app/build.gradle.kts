plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    namespace = "com.r4mika.e_learning"
    compileSdk = 34


    defaultConfig {
        applicationId = "com.r4mika.e_learning"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    buildFeatures {
        viewBinding = true
        compose = true
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.firebase.auth)
    implementation(libs.firebase.database)
    implementation(libs.firebase.storage)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.activity.compose)
    implementation(platform(libs.compose.bom))
    implementation(libs.ui)
    implementation(libs.ui.graphics)
    implementation(libs.ui.tooling.preview)
    implementation(libs.material3)
    implementation(libs.firebase.firestore.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    //fragment dependency
    implementation("com.github.ismaeldivita:chip-navigation-bar:1.4.0")

    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.4.0")

    //circle image for profile
    implementation("de.hdodenhof:circleimageview:3.1.0")

    //picasso github dependency
    implementation("com.squareup.picasso:picasso:2.8")

    implementation("com.google.android.exoplayer:exoplayer:2.14.1")
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.ui.test.junit4)
    debugImplementation(libs.ui.tooling)
    debugImplementation(libs.ui.test.manifest)

    //chat with AI
    implementation("com.google.ai.client.generativeai:generativeai:0.7.0")

    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    implementation("com.google.android.material:material:1.5.0")
    implementation("com.google.android.material:material:1.10.0")
    implementation("com.google.android.material:material:1.9.0")

    implementation("androidx.navigation:navigation-ui-ktx:2.7.3")

    //upload reel view
    implementation("com.github.bumptech.glide:glide:4.16.0")

    //new chatbot
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:okhttp:4.11.0")

    //fetched notification
    implementation("com.google.firebase:firebase-database:20.3.0")

    //live streaming
    implementation("com.github.ZEGOCLOUD:zego_uikit_prebuilt_live_streaming_android:+")

    //fetch the realtime notification in database
    implementation("com.google.firebase:firebase-database:20.2.1")

    //realtime notification send to the user device
    implementation("com.google.firebase:firebase-messaging:23.3.1")

    //payment
    implementation("com.razorpay:checkout:1.6.26")

    implementation("com.google.ai.client.generativeai:generativeai:0.7.0")

    implementation("com.squareup.okhttp3:okhttp:4.9.3")

    implementation("com.squareup.okhttp3:okhttp:4.9.3")


}