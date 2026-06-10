import org.jetbrains.kotlin.gradle.plugin.mpp.apple.XCFramework

plugins {
    alias(libs.plugins.kmptemplate.kotlinMultiplatform)
    alias(libs.plugins.kmptemplate.shared)
    alias(libs.plugins.ktlint)
}

ktlint {
    android = true
    outputToConsole = true
    outputColorName = "RED"
}

kotlin {

    iosX64()
    iosArm64()
    iosSimulatorArm64()


    cocoapods {
        version = "1.16.2"
        summary = "Shared module for iOS"
        homepage = "https://yourhomepage.com"
        podfile = project.file("../iosApp/Podfile")
        ios.deploymentTarget = "15.0"
        framework {
            baseName = "shared"
            isStatic = true
        }
    }

    compilerOptions {
        allWarningsAsErrors.set(false)
    }

    sourceSets {
        commonTest {
            dependencies {

            }
        }
        commonMain {
            dependencies {

            }
        }

        androidMain {
            dependencies {


            }
        }
        iosMain {
            dependencies {

            }
        }

    }

    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
        compilerOptions {
            allWarningsAsErrors = false
        }
    }

    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinNativeCompile>().configureEach {
        compilerOptions.freeCompilerArgs.add("-linker-options")
        compilerOptions.freeCompilerArgs.add("-ObjC")
    }


//    configurations.all {
//        resolutionStrategy.eachDependency {
//            if (requested.group?.startsWith("androidx.compose") == true ||
//                requested.group?.startsWith("org.jetbrains.compose") == true) {
//                useVersion("1.7.1") // 🔥 hoặc "1.7.1" nếu bạn đã lên Kotlin 2.0.x
//            }
//        }
//    }

}


