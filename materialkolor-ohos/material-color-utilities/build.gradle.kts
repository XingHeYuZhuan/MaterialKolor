plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    ohosArm64()
    ohosX64()

    sourceSets {
        commonMain {
            kotlin.srcDirs(
                // 生成的 MCU 引擎，随仓库提交，上游更新时刷新
                "src/generated/mcu/commonMain/kotlin",
                // 两个手写文件，不在生成产物里
                "../../material-color-utilities/src/commonMain/kotlin",
            )
        }
    }
}
