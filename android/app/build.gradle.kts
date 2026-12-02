plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
    // Firebase: reads android/app/google-services.json
    id("com.google.gms.google-services")
}

android {
    namespace = "com.h2.game.block_blast"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.h2.game.block_blast"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    signingConfigs {
        create("release") {
            // Lưu ý: Dùng getProperty và dấu ngoặc kép ""
            keyAlias = "upload"
            keyPassword = "123456"
            storeFile = file("D:/Project/BlockBlast/Upload/jks_pass_123456/upload-keystore.jks")
            storePassword = "123456"
        }
    }

    buildTypes {
        getByName("release") {
            // Gán chữ ký release vừa tạo ở trên
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
        }
    }
}

flutter {
    source = "../.."
}
