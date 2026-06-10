plugins {
    alias(libs.plugins.kmptemplate.androidApp)
}

android {
    namespace = "com.hidev.kmptemplate.android"

    defaultConfig {
        applicationId = "com.hidev.kmptemplate.android"
        versionCode = libs.versions.android.version.code.get().toInt()
        versionName = libs.versions.android.version.name.get()
    }
}

dependencies {
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.compose.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
