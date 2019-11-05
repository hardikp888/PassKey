package com.hardik.repository.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.hardik.repository.database.dao.PassKeyDao
import com.hardik.repository.database.model.PassKey

@Database(entities = [(PassKey::class)], version = 2)
abstract class PassKeyDatabase : RoomDatabase() {

    abstract fun getPasskeyDao(): PassKeyDao

    companion object {

        private var mDatabaseInstance: PassKeyDatabase? = null
        private val DATABASE_NAME: String = "PassKeyDatabase"

        public fun getInstance(context: Context): PassKeyDatabase {

            if (mDatabaseInstance == null) {

                mDatabaseInstance = Room.databaseBuilder(context.applicationContext,
                        PassKeyDatabase::class.java,
                        DATABASE_NAME).allowMainThreadQueries()
                        .addMigrations(MIGRATION_1_2)
                        .fallbackToDestructiveMigration()
                        .build()
            }

            return mDatabaseInstance as PassKeyDatabase
        }

        private val MIGRATION_1_2: Migration = object : Migration(1, 2) {

            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE passkey "
                        + " ADD COLUMN time TEXT")
            }

        }

    }


}