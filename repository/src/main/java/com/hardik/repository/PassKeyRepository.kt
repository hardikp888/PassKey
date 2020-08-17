package com.hardik.repository

import com.hardik.repository.database.PassKeyDatabase
import com.hardik.repository.database.model.PassKey
import javax.inject.Inject

class PassKeyRepository @Inject constructor(private val passKeyDatabase: PassKeyDatabase) {

    fun insertPassKey(passKey: PassKey) = passKeyDatabase.getPasskeyDao().addPassKey(passKey)

    fun getAllPassKey() = passKeyDatabase.getPasskeyDao().getAllPassKey()

    fun updatePassKey(passKey: PassKey) = passKeyDatabase.getPasskeyDao().updatePassKey(passKey)

    fun deletePassKey(passKey: PassKey) = passKeyDatabase.getPasskeyDao().deletePassKey(passKey)
}