package com.demak.app.ui.screens.emergency

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demak.app.data.model.ContactInfo
import com.demak.app.data.model.EmergencyContact
import com.demak.app.domain.contract.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class EmergencyContactViewModel @Inject constructor(
    private val repository: ContactRepository,
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _permissionGranted = MutableStateFlow(false)

    val contacts: StateFlow<List<ContactInfo>> = _query
        .flatMapLatest { q -> repository.searchContacts(q) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val savedContact: StateFlow<EmergencyContact?> = repository.getEmergencyContact()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    private val _selected = MutableStateFlow<ContactInfo?>(null)
    val selected: StateFlow<ContactInfo?> = _selected.asStateFlow()

    fun onPermissionResult(granted: Boolean) { _permissionGranted.value = granted }
    fun setQuery(q: String) { _query.value = q }
    fun select(contact: ContactInfo) { _selected.value = contact }

    fun save() {
        val c = _selected.value ?: return
        viewModelScope.launch {
            repository.setEmergencyContact(
                EmergencyContact(
                    name = c.name,
                    phoneNumber = c.phoneNumber,
                    contactUri = c.photoUri ?: "",
                    isConfigured = true,
                ),
            )
        }
    }
}
