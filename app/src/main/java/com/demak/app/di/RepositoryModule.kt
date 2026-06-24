package com.demak.app.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.demak.app.data.datastore.demakDataStore
import com.demak.app.data.repository.ContactRepositoryImpl
import com.demak.app.data.repository.FloatingMenuRepositoryImpl
import com.demak.app.data.repository.SettingsRepositoryImpl
import com.demak.app.domain.contract.ContactRepository
import com.demak.app.domain.contract.FloatingMenuRepository
import com.demak.app.domain.contract.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Provides the shared DataStore. */
@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        context.demakDataStore
}

/** Binds repository interfaces to their implementations. */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository

    @Binds
    @Singleton
    abstract fun bindContactRepository(impl: ContactRepositoryImpl): ContactRepository

    @Binds
    @Singleton
    abstract fun bindFloatingMenuRepository(impl: FloatingMenuRepositoryImpl): FloatingMenuRepository
}
