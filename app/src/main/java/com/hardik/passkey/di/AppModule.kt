package com.hardik.passkey.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.hardik.repository.PassKeyRepository
import com.hardik.repository.PreferenceRepository
import com.hardik.repository.database.PassKeyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ApplicationComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

private const val DATABASE_NAME: String = "PassKeyDatabase"

@InstallIn(ApplicationComponent::class)
@Module
object AppModule {

    @Provides
    @Singleton
    fun providePreference(@ApplicationContext appContext: Context): PreferenceRepository {
        return PreferenceRepository(appContext)
    }

    @Provides
    @Singleton
    fun provideDataBase(@ApplicationContext appContext: Context): PassKeyDatabase {
        return Room.databaseBuilder(appContext,
                PassKeyDatabase::class.java,
                DATABASE_NAME).allowMainThreadQueries()
                .addMigrations(MIGRATION_1_2)
                .fallbackToDestructiveMigration()
                .build()

    }

    @Provides
    @Singleton
    fun provideRepository(passKeyDatabase: PassKeyDatabase): PassKeyRepository {
        return PassKeyRepository(passKeyDatabase)
    }

    private val MIGRATION_1_2: Migration = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL("ALTER TABLE passkey "
                    + " ADD COLUMN time TEXT")
        }

    }

}