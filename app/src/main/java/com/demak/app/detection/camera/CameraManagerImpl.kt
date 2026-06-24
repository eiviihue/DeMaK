package com.demak.app.detection.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.demak.app.detection.face.FaceMeshProcessor
import com.demak.app.domain.contract.CameraManager
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.concurrent.Executors
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Binds the front camera via CameraX and streams frames into [FaceMeshProcessor].
 */
@Singleton
class CameraManagerImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val faceMeshProcessor: FaceMeshProcessor,
) : CameraManager {

    private val _isCameraActive = MutableStateFlow(false)
    override val isCameraActive: StateFlow<Boolean> = _isCameraActive.asStateFlow()

    private val analysisExecutor = Executors.newSingleThreadExecutor()
    private var cameraProvider: ProcessCameraProvider? = null
    private var lastTimestampMs = 0L

    override fun startCamera(lifecycleOwner: LifecycleOwner, previewView: PreviewView?) {
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            val provider = future.get()
            cameraProvider = provider

            val analysis = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_RGBA_8888)
                .build()
                .also { it.setAnalyzer(analysisExecutor, ::analyze) }

            val useCases = mutableListOf<androidx.camera.core.UseCase>(analysis)
            previewView?.let { pv ->
                val preview = Preview.Builder().build()
                preview.setSurfaceProvider(pv.surfaceProvider)
                useCases.add(preview)
            }

            try {
                provider.unbindAll()
                provider.bindToLifecycle(
                    lifecycleOwner,
                    CameraSelector.DEFAULT_FRONT_CAMERA,
                    *useCases.toTypedArray(),
                )
                _isCameraActive.value = true
            } catch (e: Exception) {
                _isCameraActive.value = false
            }
        }, ContextCompat.getMainExecutor(context))
    }

    private fun analyze(imageProxy: androidx.camera.core.ImageProxy) {
        try {
            // Rotate to upright; FaceLandmarker fails to detect a sideways face,
            // which is why no cursor appeared in portrait.
            val rotation = imageProxy.imageInfo.rotationDegrees
            val raw = imageProxy.toBitmap()
            val bitmap = if (rotation != 0) {
                val m = android.graphics.Matrix().apply { postRotate(rotation.toFloat()) }
                android.graphics.Bitmap.createBitmap(raw, 0, 0, raw.width, raw.height, m, true)
            } else {
                raw
            }
            // MediaPipe LIVE_STREAM requires strictly increasing timestamps.
            var ts = System.currentTimeMillis()
            if (ts <= lastTimestampMs) ts = lastTimestampMs + 1
            lastTimestampMs = ts
            faceMeshProcessor.process(bitmap, ts)
        } catch (_: Exception) {
            // Drop the frame on conversion/detection errors.
        } finally {
            imageProxy.close()
        }
    }

    override fun stopCamera() {
        cameraProvider?.unbindAll()
        _isCameraActive.value = false
    }
}
