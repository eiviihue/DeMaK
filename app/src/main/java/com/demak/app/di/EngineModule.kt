package com.demak.app.di

import com.demak.app.detection.CalibrationManagerImpl
import com.demak.app.detection.gesture.GestureRecognitionEngineImpl
import com.demak.app.domain.contract.CalibrationManager
import com.demak.app.domain.contract.GestureRecognitionEngine
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Binds the detection engines to their interfaces. */
@Module
@InstallIn(SingletonComponent::class)
abstract class EngineModule {

    @Binds
    @Singleton
    abstract fun bindGestureRecognitionEngine(impl: GestureRecognitionEngineImpl): GestureRecognitionEngine

    @Binds
    @Singleton
    abstract fun bindCalibrationManager(impl: CalibrationManagerImpl): CalibrationManager
}
