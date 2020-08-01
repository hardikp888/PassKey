package com.hardik.repository

import com.hardik.repository.database.PassKeyDatabase
import com.hardik.repository.database.model.PassKey
import javax.inject.Inject

class PassKeyRepository @Inject constructor(private val passKeyDatabase: PassKeyDatabase) {

    fun insertPassKey(passKey: PassKey) = passKeyDatabase.getPasskeyDao().addPassKey(passKey)

    fun getAllPassKey() = passKeyDatabase.getPasskeyDao().getAllPassKey()
}