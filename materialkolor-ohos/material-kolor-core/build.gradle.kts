plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlin.compose.compiler)
    alias(libs.plugins.kotlinx.serialization)
}

kotlin {
    ohosArm64()
    ohosX64()

    sourceSets {
        commonMain {
            // ../ 引用主仓库源码，需与本模块处于同一 checkout
            kotlin.srcDirs("../../material-kolor-core/src/commonMain/kotlin")
            dependencies {
                api(project(":material-color-utilities"))
                implementation(libs.compose.runtime)
                implementation(libs.compose.ui)
                implementation(libs.compose.animation)
                implementation(libs.colormath)
                implementation(libs.kotlinx.coroutines.core)
                api(libs.kotlinx.serialization.core)
            }
        }
    }
}
