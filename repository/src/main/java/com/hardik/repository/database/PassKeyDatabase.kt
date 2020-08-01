package com.hardik.repository.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.hardik.repository.database.dao.PassKeyDao
import com.hardik.repository.database.model.PassKey


@Database(entities = [(PassKey::class)], version = 2)
abstract class PassKeyDatabase : RoomDatabase() {
    abstract fun getPasskeyDao(): PassKeyDao
}