package com.hardik.repository

import android.content.Context
import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import javax.inject.Inject

private const val PREFERENCE_NAME = "androidhive-welcome"
private const val IS_FIRST_TIME_LAUNCH = "IsFirstTimeLaunch"

class PreferenceRepository @Inject constructor(private val context: Context) {

    private val sharedPreferences: SharedPreferences =
            context.getSharedPreferences(PREFERENCE_NAME, MODE_PRIVATE)

    var isFirstTimeLaunch
        get() = sharedPreferences.getBoolean(IS_FIRST_TIME_LAUNCH, true)
        set(value) = sharedPreferences.edit().putBoolean(IS_FIRST_TIME_LAUNCH, value).apply()

}