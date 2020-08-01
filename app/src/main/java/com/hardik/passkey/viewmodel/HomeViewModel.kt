package com.hardik.passkey.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.hardik.repository.PassKeyRepository
import com.hardik.repository.database.model.PassKey

class HomeViewModel @ViewModelInject constructor(private val repository: PassKeyRepository) : ViewModel() {

    var mLivePassKey: LiveData<List<PassKey>> = repository.getAllPassKey()

    fun getAllPassKeys(): LiveData<List<PassKey>>? {
        return mLivePassKey
    }


}