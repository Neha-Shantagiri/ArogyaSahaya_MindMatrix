package com.example.arogyasahaya.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.arogyasahaya.data.local.entity.Vital
import com.example.arogyasahaya.data.repository.VitalRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VitalsViewModel(private val repository: VitalRepository) : ViewModel() {

    val allVitals: StateFlow<List<Vital>> = repository.allVitals.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addVital(systolic: Int, diastolic: Int, heartRate: Int) {
        viewModelScope.launch {
            repository.addVital(
                Vital(
                    systolic = systolic,
                    diastolic = diastolic,
                    heartRate = heartRate,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }

    class Factory(private val repository: VitalRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(VitalsViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return VitalsViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
