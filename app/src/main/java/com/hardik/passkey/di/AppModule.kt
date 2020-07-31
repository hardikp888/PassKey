package com.hardik.passkey.di

import android.content.Context
import com.hardik.repository.PreferenceRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ApplicationComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton


@InstallIn(ApplicationComponent::class)
@Module
object AppModule {

    @Provides
    @Singleton
    fun providePreference(@ApplicationContext appContext: Context): PreferenceRepository {
        return PreferenceRepository(appContext)
    }

}