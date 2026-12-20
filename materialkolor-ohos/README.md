# MaterialKolor OHOS

鸿蒙版 MaterialKolor，仓库 `materialkolor-ohos/` 目录，不发布到 Maven，通过源码 + git tag 引入。

## settings.gradle.kts

```kotlin
sourceControl {
    gitRepository(uri("https://github.com/XingHeYuZhuan/MaterialKolor.git")) {
        rootDir = "materialkolor-ohos"
        producesModule("com.materialkolor:material-kolor-material3")
    }
}
```

## build.gradle.kts

```kotlin
plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    ohosArm64()
    ohosX64()
}

dependencies {
    implementation("com.materialkolor:material-kolor-material3:6.1.0-ohos")
}
```
