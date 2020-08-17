package com.hardik.passkey.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.ViewModel
import com.hardik.repository.PassKeyRepository
import com.hardik.repository.database.model.PassKey

class ViewPassKeyViewModel @ViewModelInject constructor(val repository: PassKeyRepository) : ViewModel() {

    fun deletePassKey(passKey: PassKey) {
        repository.deletePassKey(passKey)
    }
}