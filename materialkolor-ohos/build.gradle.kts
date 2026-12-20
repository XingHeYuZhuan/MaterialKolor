plugins {
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.kotlin.compose.compiler) apply false
    alias(libs.plugins.kotlinx.serialization) apply false
}

subprojects {
    group = "com.materialkolor"
    version = "6.1.0-ohos"
}
