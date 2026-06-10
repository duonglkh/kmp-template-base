package com.hidev.kmptemplate

import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

internal fun Project.configureKotlinMultiplatform(
    extension: KotlinMultiplatformExtension
) = extension.apply {


    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }
    iosX64()
    iosArm64()
    iosSimulatorArm64()


    applyDefaultHierarchyTemplate()


    sourceSets.apply {

        val iosMain = maybeCreate("iosMain").apply {
            dependsOn(getByName("commonMain"))
        }
        listOf("iosX64Main", "iosArm64Main", "iosSimulatorArm64Main").forEach { leaf ->
            findByName(leaf)?.dependsOn(iosMain)
        }

        commonMain {
            dependencies {
                implementation(libs.findLibrary("kotlinx.serialization.json").get())
                implementation(libs.findLibrary("kotlinx.datetime").get())
                implementation(libs.findLibrary("kotlinx.coroutines.core").get())
            }
        }

    }
}