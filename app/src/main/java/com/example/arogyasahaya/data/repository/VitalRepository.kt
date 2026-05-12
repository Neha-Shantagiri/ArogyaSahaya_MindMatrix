package com.example.arogyasahaya.data.repository

import com.example.arogyasahaya.data.local.dao.VitalDao
import com.example.arogyasahaya.data.local.entity.Vital
import kotlinx.coroutines.flow.Flow

class VitalRepository(private val vitalDao: VitalDao) {
    val allVitals: Flow<List<Vital>> = vitalDao.getAllVitals()

    suspend fun addVital(vital: Vital) {
        vitalDao.insertVital(vital)
    }
}
