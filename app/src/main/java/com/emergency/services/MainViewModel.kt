package com.emergency.services

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _emergencyContacts = MutableLiveData<List<String>>()
    val emergencyContacts: LiveData<List<String>> = _emergencyContacts

    init {
        loadEmergencyContacts()
    }

    private fun loadEmergencyContacts() {
        // In a real app, this would come from a data source
        val contacts = listOf(
            "Police / Ambulance / Fire: 911",
            "Poison Control Center: 1-800-222-1222",
            "Gas Leak: Check your provider's number",
            "National Suicide Prevention Lifeline: 988"
        )
        _emergencyContacts.value = contacts
    }
}
