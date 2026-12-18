package showcase.config

import org.gradle.api.JavaVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

@Suppress("ConstPropertyName")
object AndroidConfig {
    // Latest AndroidX (Compose 1.13 / Navigation 2.10 / core 1.19) requires API 37.1.
    const val compileSdk: Int = 37
    const val compileSdkMinor: Int = 1
    const val minSdk: Int = 31
    const val targetSdk: Int = 36

    const val versionCode: Int = 1
    const val versionName: String = "1.0.0"

    val javaVersion: JavaVersion = JavaVersion.VERSION_21
    val jvmTarget: JvmTarget = JvmTarget.JVM_21
}
