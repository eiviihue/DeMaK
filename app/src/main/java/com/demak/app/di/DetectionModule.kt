package com.demak.app.di

import android.content.Context
import com.demak.app.detection.camera.CameraManagerImpl
import com.demak.app.detection.face.FaceMeshProcessor
import com.demak.app.domain.contract.CameraManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Detection-pipeline bindings (camera + face mesh). */
@Module
@InstallIn(SingletonComponent::class)
object DetectionModule {

    @Provides
    @Singleton
    fun provideFaceMeshProcessor(@ApplicationContext context: Context): FaceMeshProcessor =
        FaceMeshProcessor(context)

    @Provides
    @Singleton
    fun provideCameraManager(
        @ApplicationContext context: Context,
        faceMeshProcessor: FaceMeshProcessor,
    ): CameraManager = CameraManagerImpl(context, faceMeshProcessor)
}
