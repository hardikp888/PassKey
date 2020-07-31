package com.hardik.passkey

import android.app.Application
import android.util.Log
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class PassKeyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.i("PassKeyApplication", "PassKeyApplication initialize")
    }
}