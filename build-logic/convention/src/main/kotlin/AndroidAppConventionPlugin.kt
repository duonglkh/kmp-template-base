import com.android.build.api.dsl.ApplicationExtension
import com.hidev.kmptemplate.configureKotlinAndroid
import com.hidev.kmptemplate.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.project
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class AndroidAppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        with(pluginManager) {
            apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId)
            apply(libs.findPlugin("androidApplication").get().get().pluginId)
            apply(libs.findPlugin("composeMultiplatform").get().get().pluginId)
            apply(libs.findPlugin("compose.compiler").get().get().pluginId)
            apply(libs.findPlugin("kotlin.serialization").get().get().pluginId)
            apply(libs.findPlugin("kotlin.parcelize").get().get().pluginId)
            // Firebase is opt-in. To enable: add google-services.json under androidApp/
            // and uncomment the line below + the libs.plugins.google.services entry in root build.gradle.kts.
            // apply(libs.findPlugin("google.services").get().get().pluginId)
        }

        // Cấu hình Android Application extension dùng chung
        extensions.configure<ApplicationExtension> {
            configureKotlinAndroid(this)

            defaultConfig {
                targetSdk = libs.findVersion("android.targetSdk").get().toString().toInt()
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }

            buildTypes {
                getByName("release") {
                    isMinifyEnabled = false
                    isShrinkResources = false
                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        "proguard-rules.pro",
                    )
                }
            }

            buildFeatures {
                compose = true
            }
        }

        // Cấu hình KMP target Android + dependencies sourceSet androidMain.
        // Lưu ý: KHÔNG dùng platform(Provider) trong KotlinDependencyHandler
        // (Kotlin 2.2+ chỉ còn platform(Any) deprecated). BOM Compose nếu cần
        // đặt ở module-level dependencies { } block của androidApp/build.gradle.kts.
        extensions.configure<KotlinMultiplatformExtension> {
            androidTarget()
            sourceSets.getByName("androidMain").dependencies {
                implementation(project(":shared"))
                implementation(libs.lib("androidx.appcompat"))
                implementation(libs.lib("material"))
                implementation(libs.lib("androidx.activity"))
                implementation(libs.lib("androidx.lifecycle.runtime.ktx"))
                implementation(libs.lib("androidx.activity.compose"))
                implementation(libs.lib("compose.ui"))
                implementation(libs.lib("compose.ui.tooling.preview"))
                implementation(libs.lib("compose.material3"))
            }
        }
    }

    private fun VersionCatalog.lib(alias: String) = findLibrary(alias).get()
}
