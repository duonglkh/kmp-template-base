plugins {
    `kotlin-dsl`
}

group = "com.hidev.kmptemplate.buildlogic"

dependencies {
    compileOnly(libs.plugins.kotlin.serialization.toDep())
    compileOnly(libs.plugins.androidApplication.toDep())
    compileOnly(libs.plugins.androidLibrary.toDep())
    compileOnly(libs.plugins.kotlinCocoapods.toDep())
    compileOnly(libs.plugins.composeMultiplatform.toDep())
    compileOnly(libs.plugins.kotlinMultiplatform.toDep())
}

fun Provider<PluginDependency>.toDep() = map {
    "${it.pluginId}:${it.pluginId}.gradle.plugin:${it.version}"
}

gradlePlugin {
    plugins {
        register("kotlinMultiplatform") {
            id = "com.hidev.kmptemplate.kotlinMultiplatform"
            implementationClass = "KotlinMultiplatformConventionPlugin"
        }
        register("shared") {
            id = "com.hidev.kmptemplate.shared"
            implementationClass = "SharedConventionPlugin"
        }
        register("androidApp") {
            id = "com.hidev.kmptemplate.androidApp"
            implementationClass = "AndroidAppConventionPlugin"
        }
    }
}