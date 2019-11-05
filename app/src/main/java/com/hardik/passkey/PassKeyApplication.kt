package com.hardik.passkey

import android.app.Application
import android.util.Log

class PassKeyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.i("PassKeyApplication", "PassKeyApplication initialize")
    }
}