package com.hardik.repository.database.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.hardik.repository.database.model.PassKey

@Dao
interface PassKeyDao {

    @Query("SELECT * FROM passkey")
    fun getAllPassKey(): LiveData<List<PassKey>>

    @Query("SELECT * FROM passkey WHERE id = :passkeyID")
    fun getPassKey(passkeyID: Int): PassKey

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun addPassKey(passkey: PassKey): Long

    @Delete
    fun deletePassKey(passkey: PassKey)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    fun updatePassKey(passkey: PassKey) : Int

    @Query("SELECT * FROM passkey")
    fun getPassKeys() : List<PassKey>

}