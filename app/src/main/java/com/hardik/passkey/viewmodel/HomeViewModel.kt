package com.hardik.passkey.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import android.util.Log
import com.hardik.repository.database.PassKeyDatabase
import com.hardik.repository.database.model.PassKey

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    val TAG: String = "BaseViewModel"
    var mDatabase: PassKeyDatabase? = null
    var mLivePassKey: LiveData<List<PassKey>>? = null


    init {
        mDatabase = PassKeyDatabase.getInstance(getApplication())
        mLivePassKey = mDatabase?.getPasskeyDao()?.getAllPassKey()
    }


    fun getAllPassKeys(): LiveData<List<PassKey>>? {
        return mLivePassKey
    }


}