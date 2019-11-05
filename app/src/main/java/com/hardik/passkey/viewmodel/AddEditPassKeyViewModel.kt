package com.hardik.passkey.viewmodel

import android.app.Application
import android.text.TextUtils
import android.util.Log
import com.hardik.repository.firebase.FirebaseManager
import com.hardik.repository.database.model.PassKey

class AddEditPassKeyViewModel : BaseViewModel {

    constructor(application: Application) : super(application)

    //0 - Add
    //1 - View
    //2 - Edit
    var PASSKEY_MODE: Int = 0


    fun savePassKey(passkey: PassKey) {
        val result: Long? = mDatabase?.getPasskeyDao()?.addPassKey(passkey)
        FirebaseManager().storePassKey(passkey)
        Log.d(TAG, "Passkey data added : $result")
    }


    fun updatePassKey(passkey: PassKey) {
        val result: Int? = mDatabase?.getPasskeyDao()?.updatePassKey(passkey)
        FirebaseManager().storePassKey(passkey)
        Log.d(TAG, "Passkey data updated : $result")
    }

    fun validateData(passkey: PassKey): Boolean {

        var result = true

        if (TextUtils.isEmpty(passkey.title)) {
            result = false
        }

        if (TextUtils.isEmpty(passkey.password) || TextUtils.isEmpty(passkey.confirmPassword)) {
            result = false
        }

        if (!passkey.password.equals(passkey.confirmPassword, false)) {
            result = false
        }

        Log.d(TAG, "Passkey data validation pass : $result")
        return result
    }

    public fun getPassKey(id: Int): PassKey? {
        return mDatabase?.getPasskeyDao()?.getPassKey(id)
    }

    public fun deletePassKey(passkey: PassKey) {
        mDatabase?.getPasskeyDao()?.deletePassKey(passkey)
    }

    public fun setPassKeyMode(passKeyMode: Int) {
        PASSKEY_MODE = passKeyMode
    }

    public fun getPassKeyMode(): Int {
        return PASSKEY_MODE
    }

    companion object {
        const val PASSKEY_MODE_ADD = 0
        const val PASSKEY_MODE_VIEW = 1
        const val PASSKEY_MODE_EDIT = 2
    }
}