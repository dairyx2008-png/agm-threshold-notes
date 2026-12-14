package com.example.agm.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("agm-threshold-notes", "engine ready=$ok ($message)") }
    }
}
