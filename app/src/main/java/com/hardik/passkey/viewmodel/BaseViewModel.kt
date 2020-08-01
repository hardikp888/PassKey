package com.hardik.passkey.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.hardik.repository.database.PassKeyDatabase

open class BaseViewModel : AndroidViewModel {

    val TAG: String = "BaseViewModel"
    var mDatabase: PassKeyDatabase? = null

    constructor(application: Application) : super(application)

    /*init {
        mDatabase = PassKeyDatabase.getInstance(getApplication())
    }*/


}