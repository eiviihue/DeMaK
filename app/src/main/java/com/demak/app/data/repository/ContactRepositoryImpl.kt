package com.demak.app.data.repository

import android.content.Context
import android.provider.ContactsContract
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.demak.app.data.model.ContactInfo
import com.demak.app.data.model.EmergencyContact
import com.demak.app.domain.contract.ContactRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContactRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dataStore: DataStore<Preferences>,
) : ContactRepository {

    private object Keys {
        val EC_NAME = stringPreferencesKey("emergency_name")
        val EC_PHONE = stringPreferencesKey("emergency_phone")
        val EC_URI = stringPreferencesKey("emergency_uri")
    }

    override fun getAllContacts(): Flow<List<ContactInfo>> = flow {
        emit(queryContacts(null))
    }.flowOn(Dispatchers.IO)

    override fun searchContacts(query: String): Flow<List<ContactInfo>> = flow {
        emit(queryContacts(query.ifBlank { null }))
    }.flowOn(Dispatchers.IO)

    private fun queryContacts(query: String?): List<ContactInfo> {
        val projection = arrayOf(
            ContactsContract.CommonDataKinds.Phone.CONTACT_ID,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER,
            ContactsContract.CommonDataKinds.Phone.PHOTO_URI,
        )
        val selection: String?
        val args: Array<String>?
        if (query.isNullOrBlank()) {
            selection = null
            args = null
        } else {
            selection = "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} LIKE ?"
            args = arrayOf("%$query%")
        }
        val results = LinkedHashMap<String, ContactInfo>()
        context.contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            projection,
            selection,
            args,
            "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} ASC",
        )?.use { c ->
            val idIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.CONTACT_ID)
            val nameIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
            val numIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER)
            val photoIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.PHOTO_URI)
            while (c.moveToNext()) {
                val id = c.getString(idIdx) ?: continue
                // De-dupe by contact id (a contact may have multiple numbers).
                if (results.containsKey(id)) continue
                results[id] = ContactInfo(
                    id = id,
                    name = c.getString(nameIdx) ?: "",
                    phoneNumber = c.getString(numIdx) ?: "",
                    photoUri = c.getString(photoIdx),
                )
            }
        }
        return results.values.toList()
    }

    override suspend fun setEmergencyContact(contact: EmergencyContact) {
        dataStore.edit {
            it[Keys.EC_NAME] = contact.name
            it[Keys.EC_PHONE] = contact.phoneNumber
            it[Keys.EC_URI] = contact.contactUri
        }
    }

    override fun getEmergencyContact(): Flow<EmergencyContact?> = dataStore.data.map { p ->
        val name = p[Keys.EC_NAME]
        val phone = p[Keys.EC_PHONE]
        if (name.isNullOrBlank() || phone.isNullOrBlank()) {
            null
        } else {
            EmergencyContact(
                name = name,
                phoneNumber = phone,
                contactUri = p[Keys.EC_URI] ?: "",
                isConfigured = true,
            )
        }
    }
}
