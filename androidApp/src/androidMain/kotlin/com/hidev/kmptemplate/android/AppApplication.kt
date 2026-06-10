package com.hidev.kmptemplate.android

import android.app.Application

class AppApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Init analytics, crashlytics, notification SDKs, etc. here.
    }
}
