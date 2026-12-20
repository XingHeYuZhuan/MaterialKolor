plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlin.compose.compiler)
}

kotlin {
    ohosArm64()
    ohosX64()

    sourceSets {
        commonMain {
            // ../ 引用主仓库源码，需与本模块处于同一 checkout
            kotlin.srcDirs("../../material-kolor-material3/src/commonMain/kotlin")
            dependencies {
                api(project(":material-kolor-core"))
                implementation(libs.compose.runtime)
                implementation(libs.compose.ui)
                implementation(libs.compose.foundation)
                implementation(libs.compose.animation)
                implementation(libs.compose.material3)
            }
        }
    }
}
