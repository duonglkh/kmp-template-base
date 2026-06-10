import com.android.build.api.dsl.LibraryExtension
import com.hidev.kmptemplate.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.compose.ComposeExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import com.hidev.kmptemplate.configureKotlinAndroid

class SharedConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        with(pluginManager) {
            apply(libs.findPlugin("composeMultiplatform").get().get().pluginId)
            apply(libs.findPlugin("compose.compiler").get().get().pluginId)
        }

        val composeDeps = extensions.getByType<ComposeExtension>().dependencies

        extensions.configure<LibraryExtension>(::configureKotlinAndroid)

        extensions.configure<KotlinMultiplatformExtension> {

            iosX64()
            iosArm64()
            iosSimulatorArm64()

            // ✅ BẮT BUỘC: đảm bảo iosMain tồn tại và nối các leaf
            val iosMain = sourceSets.maybeCreate("iosMain").apply {
                dependsOn(sourceSets.getByName("commonMain"))
            }
            listOf("iosX64Main", "iosArm64Main", "iosSimulatorArm64Main").forEach { leaf ->
                sourceSets.findByName(leaf)?.dependsOn(iosMain)
            }

            sourceSets.apply {

                commonTest {
                    dependencies {
                        implementation(kotlin("test"))
                        implementation(kotlin("test-common"))
                        implementation(kotlin("test-annotations-common"))

                        implementation(libs.findLibrary("kotest.framework.engine").get())
                        implementation(libs.findLibrary("kotest.assertions.core").get())
                        implementation(libs.findLibrary("kotest.property").get())
                        implementation(libs.findLibrary("ktor.mock").get())
                        implementation(libs.findLibrary("coroutines.test").get())
                        implementation(libs.findLibrary("turbine.turbine").get())
                        implementation(libs.findLibrary("mockk.io").get())

                        @OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
                        implementation(composeDeps.uiTest)
                    }
                }

                commonMain {
                    dependencies {
                        api(composeDeps.runtime)
                        api(composeDeps.foundation)
                        api(composeDeps.animation)
                        implementation(composeDeps.material3)
                        @OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
                        implementation(composeDeps.components.resources)
                        api(composeDeps.materialIconsExtended)
                        implementation(composeDeps.components.uiToolingPreview)
                        implementation(libs.findLibrary("ktor.core").get())
                        implementation(libs.findLibrary("ktor.logging").get())
                        implementation(libs.findLibrary("ktor.serialization").get())
                        implementation(libs.findLibrary("ktor.negotiation").get())
                        implementation(libs.findLibrary("kotlinx.serialization.json").get())
                        implementation(libs.findLibrary("kotlinx.datetime").get())
                        implementation(libs.findLibrary("kotlinx.coroutines.core").get())
                        implementation(libs.findLibrary("androidx.datastore.preferences").get())
                        api(libs.findLibrary("compose.navigation").get())
                        api(libs.findLibrary("androidx.lifecycle.viewmodel.compose").get())
                        api(libs.findLibrary("koin.core").get())
                        api(libs.findLibrary("koin.compose").get())
                        api(libs.findLibrary("coil3").get())
                        api(libs.findLibrary("coil3.network").get())
                    }
                }

                androidMain {
                    dependencies {
                        api(libs.findLibrary("androidx.activity.compose").get())
                        api(libs.findLibrary("androidx.appcompat").get())
                        api(libs.findLibrary("androidx.core").get())
                        implementation(composeDeps.preview)
                        implementation(libs.findLibrary("koin.android").get())
                        implementation(libs.findLibrary("ktor.okhttp").get())
                        implementation(libs.findLibrary("system.ui.controller").get())
                        implementation(libs.findLibrary("accompanist.permissions").get())
                        implementation(libs.findLibrary("maps.compose").get())
                        implementation(libs.findBundle("play.services").get())
                        api(libs.findLibrary("coil3.gif").get())
                        api(libs.findLibrary("coil3.svg").get())
                        api(libs.findLibrary("coil3.core").get())
                        api(libs.findLibrary("coil3.video").get())
                    }
                }

                iosMain {
                    dependencies {
                        implementation(libs.findLibrary("ktor.darwin.ios").get())
                        implementation(libs.findLibrary("ktor.ios").get())
                    }
                }
            }
        }
    }
}