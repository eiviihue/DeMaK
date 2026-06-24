package com.demak.app.service.emergency

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.demak.app.domain.contract.ContactRepository
import com.demak.app.domain.contract.EmergencyCallManager
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/** Call-only SOS: dials the configured emergency contact via ACTION_CALL. */
@Singleton
class EmergencyCallManagerImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val contactRepository: ContactRepository,
) : EmergencyCallManager {

    override suspend fun callEmergencyContact(): Result<Unit> {
        val contact = contactRepository.getEmergencyContact().first()
        val number = contact?.phoneNumber
        return try {
            val action = if (number.isNullOrBlank()) Intent.ACTION_DIAL else Intent.ACTION_CALL
            val uri = Uri.parse("tel:${number ?: ""}")
            val intent = Intent(action, uri).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            Result.success(Unit)
        } catch (e: SecurityException) {
            // CALL_PHONE not granted; fall back to the dialer.
            try {
                val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${number ?: ""}"))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(dial)
                Result.success(Unit)
            } catch (e2: Exception) {
                Result.failure(e2)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun hasEmergencyContact(): Flow<Boolean> =
        contactRepository.getEmergencyContact().map { it != null }
}
