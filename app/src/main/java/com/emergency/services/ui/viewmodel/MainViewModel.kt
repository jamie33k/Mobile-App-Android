package com.emergency.services.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.emergency.services.data.model.EmergencyService

class MainViewModel : ViewModel() {

    private val _services = MutableLiveData<List<EmergencyService>>()
    val services: LiveData<List<EmergencyService>> = _services

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadEmergencyServices(category: String? = null) {
        _isLoading.value = true
        // In a real app, this would come from a data source
        val allServices = listOf(
            EmergencyService("1", "General Hospital", "Hospital", "123 Main St", "555-1234"),
            EmergencyService("2", "City Police Department", "Police", "456 Oak Ave", "555-5678"),
            EmergencyService("3", "Fire Station 3", "Fire", "789 Pine Ln", "555-9012"),
            EmergencyService("4", "Community Pharmacy", "Pharmacy", "101 Maple Dr", "555-3456")
        )

        val filteredServices = if (category != null) {
            allServices.filter { it.category.equals(category, ignoreCase = true) }
        } else {
            allServices
        }

        _services.value = filteredServices
        _isLoading.value = false
    }
}
