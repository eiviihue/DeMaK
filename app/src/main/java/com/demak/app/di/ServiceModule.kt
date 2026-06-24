package com.demak.app.di

import com.demak.app.domain.contract.EmergencyCallManager
import com.demak.app.service.emergency.EmergencyCallManagerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Binds system-service helpers to their interfaces. */
@Module
@InstallIn(SingletonComponent::class)
abstract class ServiceModule {

    @Binds
    @Singleton
    abstract fun bindEmergencyCallManager(impl: EmergencyCallManagerImpl): EmergencyCallManager
}
